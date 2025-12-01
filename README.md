
Flipkart Automation Testing – Selenium WebDriver
This project automates a real-world e-commerce scenario on Flipkart as part of the Testing Assignment provided by Escrow Stack. It covers end-to-end validations such as filtering products, sorting, product availability checks, navigating between pages, and capturing screenshots.
Project Overview
Using Java + Selenium WebDriver  Chrome Driver, this script performs the following automated flow:

🔹 Automation Steps

1. Launch Flipkart India website.
2. Close the login popup (if displayed).
3. Search for “Bluetooth Speakers”.
4. Apply filters:
•	Brand → boAt
•	Customer Rating → 4★ & above
5. Sort results by Price: Low to High.
6. From the first product in the results:
7.Open the product in a new tab.
8.Check if Available Offers section exists
9.If present → print number of offers in the console.
🔹 Scenario Handling
Scenario 1: Product is Available

If the product has an “Add to Cart” button:
Click Add to Cart
Navigate to the cart page
Capture and save screenshot → cart_result.png


Scenario 2: Product is NOT Available

If any of these are true:

“Add to Cart” button missing

“Add to Cart” button disabled

“Out of Stock” displayed

Then:

DO NOT click anything

Print: “Product unavailable — could not be added to cart.”

Capture and save product page screenshot → result.png

🛠 Tech Stack

Tool				      Purpose

Java			          	:	Programming language
Selenium WebDriver		:	Browser automation
ChromeDriver	      	:	Browser driver
Maven				          :	Dependencies & project management

How to Run the Project?

Prerequisites
JDK 8 or above
Maven installed
Chrome browser
ChromeDriver (version matched with Chrome)

 Screenshots
Screenshots are automatically saved in /screenshots/ folder:
cart_result.png → Add-to-cart successful
result.png → Product unavailable

Contact
For any queries, feel free to reach out.
Author: Mamata_Nandihalli

