# The Application Flow
This markdown file describes the application flow for this application from 3 different perspectives: **the school director, the teacher, and the student**.

## Application flow for the school director.

### If the school does not exist:

- The main page has an option to create a new school account.

- The school director creates a new school account and an account for themselves.

    - Fields for school are:

        - School name
        - School address

    - Fields for school director are:

        - Name
        - Surname
        - Phone number
        - Email
        - Username
        - Password

- **The school account and the school director account are linked.**
- The school director will be informed that registration was successful with a simple pop up message.
- The school director is directed to the school director **login page**.

### If the school exists:

- The main page has an option to log in as a school director.
- The school director logs in with their account using **username and password**.
- The school director is directed to the school director dashboard.
- *Every action from now on, except logging out, returns the school director to the dashboard.*

- The school director has an option of creating a new teacher or a student account.

    - Fields for teacher are:

        - Name
        - Surname
        - Teaches subject
        - Phone number
        - Email (unique)
        - Username (unique)
        - Password

    - Fields for student are:

        - Name
        - Surname
        - Grade
        - Phone number
        - Email (unique)
        - Parent phone number
        - Parent email
        - Username (unique)
        - Password

- In case a username or email is already in use, the school director will be informed with a simple pop up.
- Otherwise, the school director will be informed that registration was successful with a simple pop up message.

- The school director has an option of editing a teacher or a student account.

    - A list of teachers and students will be displayed after the school director presses the "Edit account" button.
    - After selecting one, fields filled with the existing information will appear, and the school director can edit them. For example, if the school director wants to edit a teacher account, they will change the fields for the teacher.
    - The school director will be informed that the account was updated successfully with a simple pop up message.

- The school director has an option of deleting an active teacher or a student account.

    - A list of active teachers and students will be displayed after the school director presses the "Delete account" button.
    - After selecting one, the school director will be asked to confirm the deletion.
    - Deleting an account deactivates it and preserves all associated data.
    - The school director will be informed that the account was deleted successfully with a simple pop up message.

    - The school director has a separate cleanup option to permanently delete accounts and their data.

        - A list of deactivated accounts will be displayed after the school director presses the "Cleanup accounts" button.
        - After selecting one, the school director will be asked to confirm the permanent deletion.
        - Permanently deleting an account removes all associated data.
        - The school director will be informed that the account was deleted successfully with a simple pop up message.

- The school director has an option of seeing tables containing information about every active or inactive teacher and student account.
- The school director has an option of logging out, in which case they are directed to the main page.

## Application flow for the teacher

### If the teacher does not exist:

- Teacher registration is handled by school director. (See *Application flow for the school director*)

### If the teacher exists:

- The main page has an option to log in as a teacher.
- The teacher logs in with their account using **username and password**.
- The teacher is directed to the teacher dashboard.
- The teacher has an option of searching for a student by their name, surname, and/or grade (class).

    - After the teacher enters the name and surname, a list of matching students will be displayed.

    - The teacher can select a student, which will show following information about them:

        - Phone number
        - Email
        - Parent phone number
        - Parent email

- The teacher dashboard will show a list of all classes (grades, for example "10A") that the teacher teaches.
- The teacher can click on a class, which will cause the teacher to be directed to the class dashboard.
- *Every action from now on, except logging out, returns the teacher to the class dashboard.*

- In the class dashboard, teacher has an option of submitting an assignment.

    - Fields for assignment:

        - Assignment title
        - Assignment description
        - Deadline (date and time)

    - The teacher will be informed that the assignment was submitted successfully with a simple pop up message.

- The teacher has an option of editing an assignment.

    - A list of assignments will be displayed after the teacher presses the "Edit assignment" button.
    - After selecting one, fields filled with the existing information will appear, and the teacher can edit them.
    - The teacher will be informed that the assignment was updated successfully with a simple pop up message.

- The teacher has an option of deleting an assignment.

    - A list of assignments will be displayed after the teacher presses the "Delete assignment" button.
    - After selecting one, the teacher will be asked to confirm the deletion.
    - Deleting an assignment removes it from the class dashboard.
    - The teacher will be informed that the assignment was deleted successfully with a simple pop up message.

- **Editing or deleting an assignment will only be allowed if no grades were already posted to that assignment.**

- The teacher has an option of grading the assignment.

    - A list of assignments will be displayed after the teacher presses the "Grade assignment" button.
    - After selecting one, a list of students for that class will be displayed.
    - The teacher can select a student from the list and enter the grade for that student.
    - The teacher can enter grades for multiple students.
    - The teacher can confirm the grading process, which will save the grades and return to the class dashboard.
    - The teacher will be informed that the grades were posted successfully with a simple pop up message.

- The teacher has an option of posting a grade for a student. Note that this grade is **not bound to any assignment**.

    - After the teacher presses the "Post grade" button, a list of students for that class will be displayed.
    - The teacher can select a student from the list and enter the grade for that student.
    - The teacher can enter grades for multiple students.
    - The teacher can confirm the grading process, which will save the grades and return to the class dashboard.
    - The teacher will be informed that the grades were posted successfully with a simple pop up message.

- The teacher has an option of exiting the class dashboard, which will return the teacher to the teacher dashboard.
- The teacher has an option of logging out, in which case they are directed to the main page.

## Application flow for the student

### If the student does not exist:

- Student registration is handled by school director. (See *Application flow for the school director*)

### If the student exists:

- The main page has an option to log in as a student.
- The student logs in with their account using **username and password**.
- The student is directed to the student dashboard.
- *Every action from now on, except logging out, returns the student to the dashboard.*
- The student has an option to view their grades which will show a table, that shows grades for each subject, ordered chronologically.

- The student has an option to view pending assignments which will show a list of assignments, regardless of the subject, ordered chronologically.

    - The student has an option to filter all the assignments by subject.

- The student has an option of logging out, in which case they are directed to the main page.