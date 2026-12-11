2. 
I dont think I ran into any issue while creating a model for a single item TODO list unless you would count me being confused about whether editing the input field should be in the event flow graph or me considering if it is a problem when the input field is empty and the "Add to List" button was pressed. I also considered that it might have been better to just remove the "[-]" and the "[+]" buttons since it just adds an unnecessary step to the application which makes it useless and unfriendly to use. 
The events that have restrictions on their ordering relative to other events are: 
    1. The "[+]" button must be clicked before interacting with the input field, "Add to List" button, or the "[-]" button.
    2. Depending on how many "Add to List" button you clicked, you can click on that same amount of "Delete" buttons.
    3. If you have less than 3 items in the TODO list, the "Add to List" button will be present if the "[-]" button is displayed.

3. 
If this event flow graph modeling a maximum of one item list were the basis for all of my tests, some problems that might not be discovered are:
    1. The ability to correctly delete an item when multiple items exist in the list.
    2. The correctness of the TODO list after multiple additions and deletions of items.
A test whose behavior would not captured by such an event flow graph would be like my test where I checked to see if I could add multiple entries into the TODO list and that the application would do it and not run into any problems.
The reason that fixed size assumption might simplify testing in a good way is that it could make testing less complex espicially if you are just testing a light application so you don't need to stress test it. I guess this makes it so that the tests focuses on making sure the toggling the control, input, add, delete, and display works. This way you can check that before you increase the size to test the other stuff. 
I do think that fixed size assumption encourages testing impossible scenarios because that the only other stuff to test, making sure you can't go above the limit set, making sure the "Add to List" button actually dissapears, etc. 
I can't say for sure how much the issues will be impacted with a larger event flow graph besides being certain that it will be harder since you will need to write more test cases that are more complex. I think these issues would still get covered and might be better since you can expand on them and test for multiple item behaviors. But once you test for something like a size 3 TODO list, I don't see any impact for a change to a size 5 or greater. 