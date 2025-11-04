import requests
import pandas as pd
from constants import FIXATION_DETECTION_CONFIG, FIXATION_DETECTION_SERVER_URL, IDE_PLUGIN_SERVER_URL, COGNITIVE_LOAD_DETECTION_FIXATION_THRESHOLD



def fixationThresholdCognitiveLoadDetection(window):
        fixations = detect_fixations(window)
        avf = ComputeAverageFixationDurationPerWindow(fixations)
        if isHighCL(fixations,avf):
            EnactIDE(fixations)



def detect_fixations(data):

    payload = {'config': FIXATION_DETECTION_CONFIG, 'data': data}
    response = requests.post(FIXATION_DETECTION_SERVER_URL, json=payload)

    if response.status_code == 200:
        data = pd.DataFrame.from_records(response.json())

        # List of fixation-related attributes (column names)
        fixation_columns = [
            'FixID', 'Fixation X', 'Fixation Y',
            'Fixation Start', 'Fixation End', 'Fixation Duration',
        ]

        # Filter the DataFrame to keep only fixation-related columns
        fixation_data = data[fixation_columns]

        # Drop rows with no FixID value
        fixation_data = fixation_data.dropna(subset=['FixID'])

        # Remove duplicate rows
        fixation_data_cleaned = fixation_data.drop_duplicates()

        return fixation_data_cleaned

    else:
        print(response.raise_for_status())
        return None



def ComputeAverageFixationDurationPerWindow(fixation_data_cleaned):
    return fixation_data_cleaned['Fixation Duration'].mean()


def isHighCL(fixations,avf):

    print("Average cognitive load",avf)

    if avf>= COGNITIVE_LOAD_DETECTION_FIXATION_THRESHOLD:
        print("high CL detected")
        return True
    else:
        return False


def EnactIDE(fixations):

    payload = fixations.to_dict(orient="records")
    print(payload)
    response = requests.post(IDE_PLUGIN_SERVER_URL, json=payload)

    