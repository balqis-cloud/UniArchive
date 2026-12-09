# BALQIS RAIHANA 2506625981
# Kelas A
# Lab 09 -- 2025 

from tkinter import Tk, Canvas, Frame, Button, Label, TOP, BOTTOM, BOTH, LEFT
from tkinter.colorchooser import askcolor

class Scribble(object):
    '''a simple pen (finger) drawing application'''
    def __init__(self):
        masterWindow = Tk()
        masterWindow.title('Simple Pen (Finger) Scrible')

        # mouse coordinates and the drawing color are instance variables
        self.x, self.y = 0, 0
        self.color = '#8000FF'

        # create canvas 800 X 500
        self.canvas = Canvas(master = masterWindow, height = 500, width = 800)
        
        # bind mouse events to handlers:
        # -- pressing the left mouse button
        self.canvas.bind("<Button-1>", self.begin)
        # -- moving the mouse while holding/pressing left mouse button
        self.canvas.bind("<Button1-Motion>", self.draw)
        self.canvas.pack(expand = True, fill = BOTH)

        # create a new frame for holding the buttons
        frame1 = Frame(master=masterWindow)
        frame1.pack(side=TOP)
        self.bt_clear = Button(master=frame1, text = 'Clear', command = self.delete, bg = 'orange', fg = 'white')
        self.bt_clear.pack(side=LEFT, padx=5)
        self.bt_color = Button(master = frame1, text = 'Color', command = self.change_color, bg = self.color, fg = 'white')
        self.bt_color.pack(side=LEFT)
        self.bt_save = Button(master=frame1, text = "Save", bg = "blue", fg = "white", command = self.save)
        self.bt_save.pack(side=LEFT, padx = 5)
        self.message = Label(master=masterWindow, text = 'Press and drag the left-mouse button to draw', fg = 'blue')
        self.message.pack(side=BOTTOM)
        # start the event loop
        masterWindow.mainloop()

    def begin(self, event):
        '''handles left button click by recording mouse position
        as the start of the curve '''
        self.x = event.x
        self.y = event.y

    def draw(self, event):
        '''handles mouse motion, while pressing left button, by
        connecting the previous mouse position to the new one'''
        x1, y1 = self.x, self.y
        x2, y2 = event.x, event.y
        self.canvas.create_line(x1, y1, x2, y2, fill=self.color, width=3)
        self.x, self.y = x2, y2 # update previous point

    def delete(self):
        '''clear the canvas'''
        self.canvas.delete('all')

    def change_color(self):
        '''change the drawing color using the color chooser,
        also change the background color of the color button'''
        self.color = askcolor()[-1] #get the hex value from the color chooser
        self.bt_color['bg'] = self.color

    def save(self):
        self.canvas.postscript(file="scribble_output.ps")

if __name__ == "__main__":
    Scribble()