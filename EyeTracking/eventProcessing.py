import time
from constants import WINDOW_MS, WINDOWW_STEP
from cognitiveLoadDetection import fixationThresholdCognitiveLoadDetection
from globals import gazeData, gazeDataLock


def do_window_based_processing(window):
    return fixationThresholdCognitiveLoadDetection(window)


def process_gaze_data():
    """ Continuously processes data from gazeData using a time-based sliding window approach. """

    global gazeDataLock


    last_time_processed = 0  # Start time in milliseconds
    last_index_processed = 0  # Keep track of the last index that was processed

    while True:
        current_time = int(time.time() * 1000)  # Get the current time in milliseconds
        window_start_time = current_time - WINDOW_MS  # Set the window start time to n milliseconds ago
        window_end_time = current_time  # Set the window end time to the current time

        with gazeDataLock:
            if gazeData:
                # Ensure that we start from the last unprocessed index and only go up to the end of the list
                window = []
                for i in range(last_index_processed, len(gazeData)):
                    if gazeData[i]['systemTimestamp'] >= window_end_time:
                        break  # Exit the loop early if the timestamp exceeds the window end time
                    if gazeData[i]['systemTimestamp'] >= window_start_time:
                        window.append(gazeData[i])

                # Update the last_index_processed to the current position
                last_index_processed = i

                if window:

                    print(f"Processing data from {window_start_time} to {window_end_time}")

                    #Do window-based processing
                    do_window_based_processing(window)


                else:
                    print("No new data to process in the current window.")

            else:
                print("No gazeData available")

        time.sleep(WINDOWW_STEP/1000)