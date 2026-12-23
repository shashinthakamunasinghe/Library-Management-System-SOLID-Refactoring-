# Initial design notes
This version deliberately follows the group's initial diagram. LibraryManager owns
the lists and directly uses MySQLDatabase and EmailService. Several domain classes
also contain persistence or notification methods. This is the baseline to criticize,
not the design to keep in the final system.
