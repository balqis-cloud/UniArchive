from tkinter import Tk

# ProcessButtonEventClass.py
from tkinter import * # Import all definitions from tkinter
class ProcessButtonEvent:
    def __init__(self):
        window = Tk() # Create a window
        label = Label(master = window, text = "Welcome to Python")
        btOK = Button(window, text = "OK", fg = "red",\
                        command = self.processOK )
        btCancel = Button(window, text = "Cancel", bg = "yellow",\
                        command = self.processCancel )
        label.pack() # Place the label in the window
        btOK.pack() # Place the OK button in the window
        btCancel.pack() # Place the Cancel button in the window
        window.mainloop() # Create an event loop
    def processOK(self):
        print("OK button is clicked")
    def processCancel(self):
        print("Cancel button is clicked")
ob = ProcessButtonEvent() # invoke __init__ method

# Default color = black

from tkinter import Tk, Label, Button
class GUICounter(object):
    def __init__(self):
        self.count = 0 # instance variable
        window = Tk() # Create a window
        self.label = Label(master = window, text=str(self.count))
        btInc = Button(window, text = "Increment", bg = "cyan", command = self.processInc )
        btDec = Button(window, text = "Decrement", bg = "yellow", command = self.processDec )
        self.label.pack() # Place the label in the window
        btInc.pack() # Place the OK button in the window
        btDec.pack() # Place the Cancel button in the window
        window.mainloop() # Create an event loop

    def processInc(self):
        self.count += 1
        self.label.config(text=str(self.count)) ## bisa self.label["text"] = str()self.count

    def processDec(self):
        self.count -= 1
        self.label.config(text=str(self.count))

ob = GUICounter()