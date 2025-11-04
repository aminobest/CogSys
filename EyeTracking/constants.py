COGNITIVE_LOAD_DETECTION_FIXATION_THRESHOLD = 350

WINDOW_MS = 2000
WINDOWW_STEP = 1000
FIXATION_DETECTION_SERVER_URL = 'http://127.0.0.1:9028/eventDetection'
FIXATION_DETECTION_CONFIG =  {
                                    "fixationFilter": "IVT",
                                    "screenResolutionWidth": 1920,
                                    "screenResolutionHeight": 1080,
                                    "monitorSize": 24,
                                    "screenDistance": 60,
                                    "gapFill": True,
                                    "maxGapLength": 75,
                                    "noiseReduction": False,
                                    "filterType": "Median",
                                    "windowNoise": 3,
                                    "windowVelocity": 20,
                                    "velocityThreshold": 30,
                                    "mergeFixation": True,
                                    "maxTimeBtwFixation": 75,
                                    "maxAngleBtwFixation": 0.5,
                                    "discardShortFixation": True,
                                    "minDurationFixation": 60
                                }
IDE_PLUGIN_SERVER_URL = 'http://localhost:7777/enactOnCL'

X_SCREEN_DIMENSIONS = 1920
Y_SCREEN_DIMENSIONS = 1080

N_CONNECTION_TRIALS = 10

GAZE_ATTRIBUTES = [
    ('device_time_stamp', 1),
    #  ('left_gaze_origin_validity',  1),
    #   ('right_gaze_origin_validity',  1),
    #  ('left_gaze_origin_in_user_coordinate_system',  3),
    #  ('right_gaze_origin_in_user_coordinate_system',  3),
    #  ('left_gaze_origin_in_trackbox_coordinate_system',  3),
    #  ('right_gaze_origin_in_trackbox_coordinate_system',  3),
    ('left_gaze_point_validity',  1),
    ('right_gaze_point_validity',  1),
    ('left_gaze_point_on_display_area',  2),
    ('right_gaze_point_on_display_area',  2),
     ('left_pupil_validity',  1),
     ('right_pupil_validity',  1),
    ('left_pupil_diameter',  1),
    ('right_pupil_diameter',  1),
    ('left_gaze_origin_in_user_coordinate_system',  3),
    ('right_gaze_origin_in_user_coordinate_system',  3)
]

EYE_TRACKING_MANAGER_HOST = "0.0.0.0"
EYE_TRACKING_MANAGER_PORT = 7171