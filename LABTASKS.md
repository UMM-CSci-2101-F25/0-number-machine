# LABTASKS.md

   1. Access the starter code
   2. Use the Terminal program to complete the following steps:
      1. Navigate to the top-level folder for this lab (where `pom.xml` is
         located)
      2. Compile `Lab0Main.java` and `NumberMachine.java` using the
         command `javac -d ./target/classes/ ./src/main/java/umm2101/*.java`.
         > The `-d` option flag says I'm going to specify a directory where to place the compiled code (the files ending in `.class`). This location I specified says, "Starting here (indicated by the `.`), go to the `target` folder and then the `classes` folder." So, this command will put the compiled code in the `/target/classes`  folder. The last part says, "Starting here, navigate to the `umm2101` folder and select all of the files that end in `.java`." Since there are two such files there, it will compile them all.
      3. Run the `main` method of `Lab0Main.java` using the command `java -cp ./target/classes/ umm2101.Lab0Main`.
         > The `-cp` option flag says that I'm going to specify where the .class files can be found. The `umm2101.Lab0Main` tells us that the main method is in the umm2101 package in the Lab0Main class.
   3. Use Maven to complete the following steps:
      1. Compile all of the code for this project using the command `mvn compile`
      2. Run the main method for this project using the command `mvn exec:java`
      3. Run the JUnit tests for this project using the command `mvn test`
         * There are two tests
         * One test will fail, so it won't look too pretty
   4. Complete TODO #1: In `NumberMachine.java`, edit the `getSum()` method so that it actually returns the sum.
   5. Repeat steps 2 and 3 above to see
      what it looks like now
   6. While you do not need to complete both of the TODOs I listed in Lab 0 to earn an S grade for this lab, you *do* need to complete TODO #1, stage your changes, commit your changes, and push your committed changes to GitHub. There are many ways to do that, but here are two options:
      1. From GitKraken:
         1. You will notice WIP at the top of the list of committed changes. That shows you that your local copy of the repository is different from the remote copy and that there are uncommitted changes. Click on the WIP at the top of the list to make changed files show up to the right.
         2. Click on files to see what is different and browse the changes. You can view the changes side by side. Stage the changes either by selecting specific lines that you want to stage or by hovering over the name of the files and selecting the button that says 'stage file'.
         3. Commit the staged changes with a commit message that describes what you did.
         4. Once you commit those changes, the newest commit you made will be at the top of the list of commits. The icon for the computer (the local copy) will align at the top and the remote copy (with your GitHub org/repo icon) will be below that. You need to *push* your committed changes to GitHub so that you can see them on the remote copy, and then these two icons will be on the same line.
      2. From a Terminal program at a command prompt:
         1. Use `git commit -m "Update test file"` to commit the changes you made.
         2. Use `git push` to push to the repository the changes you made
      3. Whatever option you choose, check your repository on GitHub to be sure that the changes are visible there (and not just on your local clone of the repository).
   7. To earn an 'S' grade for this lab, go to Canvas and add a comment to your assignment that tells me that you completed this task and are aiming for an 'S' grade. You can stop here if you are not trying for an 'E' on this lab.
   8. To aim for an 'E' grade, continue.
      1. Complete TODO #2: Edit `TestNumberMachine.java` to include tests that capture all of the behavior that is currently checked only in `main`. Periodically, keep running the tests to be sure it's working how you intend.
      2. Make sure your changes that you want to include are *staged*.
      3. You can commit and push changes either using GitKraken or using the terminal/command line as described above in step 6 (including checking your remote repository on GitHub to be sure the changes are available remotely and not just on your local computer).
   9. Go to Canvas and add a comment to your assignment that tells me that you completed this task and are aiming for an 'E' grade.
