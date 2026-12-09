class A:
    def __init__(self, i = 0):
        self.i = i

class B(A):
    def __init__(self, j = 0):
        super().__init__()
        self.j = j

def main():
    b = B()
    print(b.i)
    print(b.j)

main()

#coba cari bedanya self.__i = i

import os

model_names = ["google/gemma-3-4b-it:free", "google/gemma-3-12b-it:free", "google/gemma-3-27b-it:free"] # Model yang dapat Anda pilih pada TK1
API_KEY = os.environ["OPENROUTER_API_KEY"]
USER_PROMPT = """ apa itu kucing
"""

from openai import OpenAI

client = OpenAI(
  base_url = "https://openrouter.ai/api/v1",
  api_key = API_KEY
)

completion = client.chat.completions.create(
  model = "google/gemma-3-27b-it:free", # Isi dengan nama model
  messages=[
    {
      "role": "user",
      "content": USER_PROMPT
    }
  ],
  temperature = 0 # isi sesuai kebutuhan, memengaruhi seberapa random output dari LLM
)

print(completion.choices[0].message.content)

''' Ws Number ... '''
# Display a counter with "Up" button and "Down" button
from tkinter import *
window = Tk()
window.title('Counter with Lambda')

# The model
counter = IntVar()
counter.set(0)

# The views
Button(window, text="Up", bg = "yellow", 
command = lambda: counter.set(counter.get()+1)).pack()
Button(window, text="Down", bg = "cyan",
command = lambda: counter.set(counter.get()-1)).pack()
Label(window, bg = "gray", textvariable=counter).pack()

window.mainloop()

def addmany(*num):
  total = 0
  for i in num:
    total += i
  return total