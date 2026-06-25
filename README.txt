=====================================
 SNST Vietnam | ADTechnology
 Desktop Management System v1.0.0
=====================================

PACKAGE CONTENTS
----------------
- jdk-8u202-linux-x64.rpm   : Java Runtime (required)
- snst-app-1.0.0.jar        : Application file
- install.sh                : Auto installation script
- README.txt                : This file

INSTALLATION
------------
1. Copy this folder to your Linux machine

2. Unzip the package into a new folder:
      unzip snst-app-v1.0.0.zip -d snst

   Note: If unzip is not installed, run:
      yum install unzip

3. Open Terminal inside the extracted folder:
      cd snst/release

4. Switch to root user:
      su -
      (enter root password)

5. Run the installation script:
      bash install.sh

6. Wait for installation to complete

RUN THE APP
-----------
Option A (recommended):
   snst-app

Option B (direct):
   java -jar /opt/snst-app/snst-app-1.0.0.jar

UNINSTALL
---------
   rm -rf /opt/snst-app
   rm /usr/local/bin/snst-app

IF YOU FORGOT ROOT PASSWORD
---------------------------
1. Restart the machine

2. At GRUB boot screen, press 'e' to edit

3. Use arrow key DOWN to select the line
   starting with 'kernel'

4. Press 'e' again to edit that line

5. Press 'End' key to go to end of line,
   then type a space and the word:
      single

6. Press 'Enter' to confirm

7. Press 'b' to boot into single user mode
   (no password required)

8. When terminal appears, reset root password:
      passwd root

9. Enter new password twice when prompted
   (characters will not be visible while typing)

10. Reboot the machine:
       reboot

SUPPORT
-------
   Company : SNST Vietnam
   Email   : tritin20082001@gmail.com

=====================================
 Copyright 2026 SNST Vietnam
=====================================