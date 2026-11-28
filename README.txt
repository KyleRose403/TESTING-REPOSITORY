SOLARSTOCK - Solar Panel Distribution and Inventory Management System
=====================================================================

CLASS ASSIGNMENT (6 classes each)
  Rose   : SolarStock, User, Admin, Staff, CsvRecord, InventoryException
  Nicole : Product, SolarPanel, Inverter, Battery, FileManager, InputHelper
  Jomar  : Inventory, Supplier, StockTransaction, CartItem, ProductFactory, TablePrinter

Every .java file starts with a comment line:  // Owner: <name>
Lines starting with "// >>" are short explanations added for studying.

HOW TO COMPILE AND RUN (from this folder, Java 11 or newer)
  javac -d out Rose/*.java Nicole/*.java Jomar/*.java
  java -cp out SolarStock

  (On Windows PowerShell use:  javac -d out (Get-ChildItem -Recurse -Filter *.java).FullName )

LOGINS
  Admin : admin / admin123
  Staff : staff / staff123

The program creates products.csv, suppliers.csv and transactions.csv in the folder where you run it.
