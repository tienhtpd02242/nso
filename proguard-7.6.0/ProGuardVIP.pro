-injars ../dist/148_test1.jar
-outjars ../dist/148_obf.jar

-libraryjars lib/proguard.jar
-libraryjars j2me.jar

-dontskipnonpubliclibraryclassmembers
-allowaccessmodification

-overloadaggressively
-useuniqueclassmembernames
-repackageclasses ''

-obfuscationdictionary OBF.txt
-classobfuscationdictionary OBF.txt
-packageobfuscationdictionary OBF.txt

-verbose
-dontnote
-dontwarn

-keep public class * extends javax.microedition.midlet.MIDlet