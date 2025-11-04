import threading

# globals
mt = None
gazeData = []
gazeDataLock = threading.Lock()  # Lock for thread-safe access to gazeData
