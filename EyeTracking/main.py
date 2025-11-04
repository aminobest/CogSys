import pickle
from waitress import serve
from flask import Flask, request
import threading
import tobii_research as tr
import time
import math
import threading

from constants import X_SCREEN_DIMENSIONS, Y_SCREEN_DIMENSIONS, N_CONNECTION_TRIALS, GAZE_ATTRIBUTES, EYE_TRACKING_MANAGER_HOST, EYE_TRACKING_MANAGER_PORT
from eventProcessing import process_gaze_data
from globals import mt, gazeData, gazeDataLock




def start_data_processing_thread():
    processing_thread = threading.Thread(target=process_gaze_data)
    processing_thread.daemon = True
    processing_thread.start()


def find_eyeTracker():
    global mt
    # looking for eye-tracker
    ft = []
    for i in range (0,N_CONNECTION_TRIALS):
        ft = tr.find_all_eyetrackers()
        if len(ft) == 0:
            print("No Eye Trackers found! Trying again ...")
            time.sleep(2)
        else:
            break

    # Pick first eye-tracker
    if len(ft)>0:
        mt = ft[0]
        print("Found Tobii Tracker at '%s'" % (mt.address))
        start_gaze_tracking()
        return True
    else:
        print("No Eye Trackers found!")
        return False


def start_gaze_tracking():
    global mt
    if mt is not None:
        mt.subscribe_to(tr.EYETRACKER_GAZE_DATA, gaze_data_callback, as_dictionary=True)
        start_data_processing_thread()


def sanitize_value(value):
            """ Returns the value or -1 if it is NaN. """
            return value if not math.isnan(value) else -1


def gaze_data_callback(gaze_data):

    global gazeData
    global gazeDataLock

    try:

        d = unpack_gaze_data(gaze_data)

        # Unpacking data and sanitizing it
        timestamp = sanitize_value(d[0])

        validLeft = sanitize_value(d[1])
        validRight = sanitize_value(d[2])

        leftXRatio = sanitize_value(d[3])
        leftYRatio = sanitize_value(d[4])

        rightXRatio = sanitize_value(d[5])
        rightYRatio = sanitize_value(d[6])

        leftPupilValidity = sanitize_value(d[7])
        rightPupilValidity = sanitize_value(d[8])

        leftPupilDiameter = sanitize_value(d[9])
        rightPupilDiameter = sanitize_value(d[10])

        leftXOrigin = sanitize_value(d[11])
        leftYOrigin = sanitize_value(d[12])
        leftZOrigin = sanitize_value(d[13])

        rightXOrigin = sanitize_value(d[14])
        rightYOrigin = sanitize_value(d[15])
        rightZOrigin = sanitize_value(d[16])


        entry = {
                    "Timestamp": timestamp/1000,

                    'ET_GazeLeftx': leftXRatio*X_SCREEN_DIMENSIONS,
                    'ET_GazeRightx': rightXRatio*X_SCREEN_DIMENSIONS,
                    'ET_GazeLefty': leftYRatio*Y_SCREEN_DIMENSIONS,
                    'ET_GazeRighty': rightYRatio*Y_SCREEN_DIMENSIONS,
                    'ET_DistanceLeft': leftZOrigin,
                    'ET_DistanceRight': rightZOrigin,

                    "systemTimestamp":  int(time.time() * 1000)

                    }

        with gazeDataLock:
            gazeData.append(entry)

    except Exception as e:
        print("Error in callback: ", e)


def unpack_gaze_data(gaze_data):
    x = []
    for s in GAZE_ATTRIBUTES:
        d = gaze_data[s[0]]
        if isinstance(d, tuple):
            x = x + list(d)
        else:
            x.append(d)
    return x


##TO DO: IMPLEMENT THE LOGIC TO REMOTELY START AND END EYE-TRACKING
app = Flask(__name__)
@app.route('/ET', methods = ['POST'])
def process():

    data = request.get_json()

    if data['action']=='setup':
        print(data)
        print("setup received")



if __name__ == "__main__":

    find_eyeTracker()
    serve(app, host=EYE_TRACKING_MANAGER_HOST, port=EYE_TRACKING_MANAGER_PORT)

