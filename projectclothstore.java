import java.util.Scanner;

// Base class for all clothing categories
class ClothingCategory {
    String items;
    double price;
    int choice1;
    double purchasingprice = 0;
    boolean b = true;
	static double balance1;
    Scanner sc = new Scanner(System.in);
    // Array to hold selected items
    String[] selectedItems = new String[50];
    int selectedItemCount = 0;
	int sizeSchoice1=3;
	int sizeMchoice1=3;
	int sizeLchoice1=3;

    ClothingCategory(String items, double price) {
        this.items = items;
        this.price = price;
    }

    // Method to add selected items 
    void addSelectedItem(String item, double price, int size) {
        if (size == 1) {
            selectedItems[selectedItemCount] = item + ", Size: S" + ", Price: " + price;
        } else if (size == 2) {
            selectedItems[selectedItemCount] = item + ", Size: M" + ", Price: " + price;
        } else if (size == 3) {
            selectedItems[selectedItemCount] = item + ", Size: L" + ", Price: " + price;
        }
        selectedItemCount++;
    }

    // Method to add selected footwear items(overloaded without discount)
    void footwearaddSelectedItem(String item, double price, int size) {
        if (size == 1) {
            selectedItems[selectedItemCount] = item + ", Size: 7" + ", Price: " + price;
        } else if (size == 2) {
            selectedItems[selectedItemCount] = item + ", Size: 8" + ", Price: " + price;
        } else if (size == 3) {
            selectedItems[selectedItemCount] = item + ", Size: 9" + ", Price: " + price;
        }
        selectedItemCount++;
    }

    // Common method to display items(overloaded with discount)
    void displayItems(ClothingCategory[] inventory) {
        for (int i = 0; i < inventory.length; i++) {
            System.out.println((i + 1) + ". " + inventory[i].items + "\t -\tPrice: " + inventory[i].price);
        }
    }

    // Common method for size selection
    double SizeSelection(double itemPrice, String items) {
        boolean c = true;
        while (c) {
            if (items.equals("Formal Shoes") || items.equals("Slidders") || items.equals("Sandels") || items.equals("Sliper") || items.equals("Casual Shoes")) {
                System.out.print("Enter\n1 for size 7.\n2 for size 8.\n3 for size 9.\nEnter your choice:");
                int sizechoice = sc.nextInt();
                switch (sizechoice) {
                    case 1:
                        if (sizeSchoice1 > 0) {
                            purchasingprice += itemPrice;
							sizeSchoice1--;
                            footwearaddSelectedItem(items, itemPrice, sizechoice);
							System.out.println("Item added successfully!!");
                        } else {
                            System.out.println("This item is Out of Stock !!");
                        }
                        c = false;
                        break;
                    case 2:
                        if (sizeMchoice1 > 0) {
                            purchasingprice += itemPrice;
							sizeMchoice1--;
                            footwearaddSelectedItem(items, itemPrice, sizechoice);
							System.out.println("Item added successfully!!");
                        } else {
                            System.out.println("This item is Out of Stock !!");
                        }
                        c = false;
                        break;
                    case 3:
                        if (sizeLchoice1 > 0) {
                            purchasingprice += itemPrice;
							sizeLchoice1--;
                            footwearaddSelectedItem(items, itemPrice, sizechoice);
							System.out.println("Item added successfully!!");
                        } else {
                            System.out.println("This item is Out of Stock !!");
                        }
                        c = false;
                        break;
                    default:
                        System.out.println("Enter from 1 to 3 only!!");
                }
            } else {
                System.out.print("Enter\n1 for Small size.\n2 for Medium size.\n3 for Large size.\nEnter your choice:");
                int sizechoice = sc.nextInt();
                switch (sizechoice) {
                    case 1:
                        if (sizeSchoice1 > 0) {
                            purchasingprice += itemPrice;
							sizeSchoice1--;
                            addSelectedItem(items, itemPrice, sizechoice);
							System.out.println("Item added successfully!!");
                        } else {
                            System.out.println("This item is Out of Stock !!");
                        }
                        c = false;
                        break;
                    case 2:
                        if (sizeMchoice1 > 0) {
                            purchasingprice += itemPrice;
							sizeMchoice1--;
                            addSelectedItem(items, itemPrice, sizechoice);
							System.out.println("Item added successfully!!");
                        } else {
                            System.out.println("This item is Out of Stock !!");
                        }
                        c = false;
                        break;
                    case 3:
                        if (sizeLchoice1 > 0) {
                            purchasingprice += itemPrice;
							sizeLchoice1--;
                            addSelectedItem(items, itemPrice, sizechoice);
							System.out.println("Item added successfully!!");
                        } else {
                            System.out.println("This item is Out of Stock !!");
                        }
                        c = false;
                        break;
                    default:
                        System.out.println("Enter from 1 to 3 only!!");
                }
            }
        }
        return purchasingprice;
    }

    // Method for payment calculation without discount
    double payment(double balance, double totalprice) {
        if (totalprice < balance) {
            System.out.println("Your bill amount is:" + totalprice);
            balance -= totalprice;
            System.out.println("Your balance remaining is:" + balance);
        } else {
            System.out.print("Your amount exceeds your balance!!\nAdd more amount in balance.");
        }
		selectedItemCount=0;
        return balance;
    }

    // Method for payment calculation with discount
    double payment(double balance, double totalprice, boolean applyDiscount) {
        if (totalprice < balance) {
                System.out.println("Wow you got 10% discount!!");
				totalprice-=totalprice*0.1;
                System.out.println("Your bill amount is:" + totalprice);
				balance-=totalprice;
				System.out.println("Your balance remaining is:" + balance);
            }
         else {
            System.out.print("Your amount exceeds your balance!!\nAdd more amount in balance.");
		}
		selectedItemCount=0;
        return balance;
    }

    // Method to display selected items
    void displaySelectedItems() {
        if (purchasingprice == 0) {
            System.out.println("Nothing Selected.");
        } else {
            for (int i = 0; i < selectedItemCount; i++) {
                System.out.println((i + 1) + ". " + selectedItems[i]);
            }
        }
    }

    // Method for mobile number verification
    boolean verifyMobileNumber() {
        System.out.print("Enter Your Mobile No (length should be 10):");
        String mobileno = sc.next();
        if(mobileno.length()!=10)
		{
			return false;
		}
		for(int i=0;i<mobileno.length();i++)
		{
			if(!Character.isDigit(mobileno.charAt(i)))
			{
				return false;
			}
		}
		System.out.println("Mobile number is verified.");
		return true;
    }

    // Method for captcha verification
    boolean verifyCaptcha() {
        double captcha = Math.random() * 10000 + 12349;
        int captcha1 = (int) captcha;
        System.out.println("Captcha is " + captcha1);
        System.out.print("Enter captcha:");
        int entercaptcha = sc.nextInt();
        if(captcha1 == entercaptcha)
		{
			System.out.println("Captcha is Verified.");
			return true;
		}
		else
		{
			return false;
		}
    }
	
}

// Derived class for Topwear
class Topwear extends ClothingCategory {
    ClothingCategory[] invtop = {
        new ClothingCategory("T shirt", 499),
        new ClothingCategory("Shirt", 699),
        new ClothingCategory("Sweat Shirts", 799),
        new ClothingCategory("Jackets", 1399),
        new ClothingCategory("Blazer", 5999),
    };
	
    Topwear(String items, double price) {
        super(items, price);
    }

    double topwear() {
        b = true;
        while (b) {
            System.out.print("\n*** Topwear Items ***\n\n");
            displayItems(invtop);
            System.out.print("Enter the Item you want to purchase from 1-5 or 6 to go back to Main Menu:");
            choice1 = sc.nextInt();
            if (choice1 > 0 && choice1 < 6) {
                switch (choice1) {
                    case 1:
                        purchasingprice = SizeSelection( invtop[choice1 - 1].price, invtop[choice1 - 1].items);
                        break;
                    case 2:
                        purchasingprice = SizeSelection(invtop[choice1 - 1].price, invtop[choice1 - 1].items);
                        break;
                    case 3:
                        purchasingprice = SizeSelection(invtop[choice1 - 1].price, invtop[choice1 - 1].items);
                        break;
                    case 4:
                        purchasingprice = SizeSelection(invtop[choice1 - 1].price, invtop[choice1 - 1].items);
                        break;
                    case 5:
                        purchasingprice = SizeSelection(invtop[choice1 - 1].price, invtop[choice1 - 1].items);
                        break;
                    default:
                        System.out.println("Invalid Input!!");
                }
            } else if (choice1 == 6) {
                b = false;
            } else {
                System.out.println("Enter the item from 1-5 only or 6 to go back to main menu!!");
            }
        }
        return purchasingprice;
    }
	
}

// Derived class for Bottomwear
class Bottomwear extends ClothingCategory {
    ClothingCategory[] invbottom = {
        new ClothingCategory("Jeans", 899),
        new ClothingCategory("Joggers", 999),
        new ClothingCategory("Cargo Pants", 1199),
        new ClothingCategory("Trouser", 449),
        new ClothingCategory("Formal Pant", 1299),
    };
    
    Bottomwear(String items, double price) {
        super(items, price);
    }

    double bottomwear() {
        b = true;
        while (b) {
            System.out.print("\n*** Bottomwear Items ***\n\n");
            displayItems(invbottom);
            System.out.print("Enter the Item you want to purchase from 1-5 or 6 to go back to Main Menu:");
            choice1 = sc.nextInt();
            if (choice1 > 0 && choice1 < 6) {
                switch (choice1) {
                    case 1:
                        purchasingprice = SizeSelection(invbottom[choice1 - 1].price, invbottom[choice1 - 1].items);
                        break;
                    case 2:
                        purchasingprice = SizeSelection(invbottom[choice1 - 1].price, invbottom[choice1 - 1].items);
                        break;
                    case 3:
                        purchasingprice = SizeSelection(invbottom[choice1 - 1].price, invbottom[choice1 - 1].items);
                        break;
                    case 4:
                        purchasingprice = SizeSelection(invbottom[choice1 - 1].price, invbottom[choice1 - 1].items);
                        break;
                    case 5:
                        purchasingprice = SizeSelection(invbottom[choice1 - 1].price, invbottom[choice1 - 1].items);
                        break;
                    default:
                        System.out.println("Invalid Input!!");
                }
            } else if (choice1 == 6) {
                b = false;
            } else {
                System.out.println("Enter the item from 1-5 only or 6 to go back to main menu!!");
            }
        }
        return purchasingprice;
    }
	
}

// Derived class for Footwear
class Footwear extends ClothingCategory {
    ClothingCategory[] invfoot = {
        new ClothingCategory("Formal Shoes", 1499),
        new ClothingCategory("Slidders", 599),
        new ClothingCategory("Sandels", 799),
        new ClothingCategory("Sliper", 359),
        new ClothingCategory("Casual Shoes", 1199),
    };

    Footwear(String items, double price) {
        super(items, price);
    }

		double footwear() {
        b = true;
        while (b) {
            System.out.print("\n*** Footwear Items ***\n\n");
            displayItems(invfoot);
            System.out.print("Enter the Item you want to purchase from 1-5 or 6 to go back to Main Menu:");
            choice1 = sc.nextInt();
                switch (choice1) {
                    case 1:
                        purchasingprice = SizeSelection(invfoot[choice1 - 1].price, invfoot[choice1 - 1].items);
                        break;
                    case 2:
                        purchasingprice = SizeSelection(invfoot[choice1 - 1].price, invfoot[choice1 - 1].items);
                        break;
                    case 3:
                        purchasingprice = SizeSelection(invfoot[choice1 - 1].price, invfoot[choice1 - 1].items);
                        break;
                    case 4:
                        purchasingprice = SizeSelection(invfoot[choice1 - 1].price, invfoot[choice1 - 1].items);
                        break;
                    case 5:
                        purchasingprice = SizeSelection(invfoot[choice1 - 1].price, invfoot[choice1 - 1].items);
                        break;
					case 6:
						b=false;
						break;
                    default:
                        System.out.println("Invalid Input!!");
						System.out.println("Enter the item from 1-5 only or 6 to go back to main menu!!");
						break;
                }
				System.out.println();
        }
        return purchasingprice;
    }

    // Overriding the displaySelectedItems method for Footwear
    void displaySelectedItems() {
        if (purchasingprice == 0) {
            System.out.println("Nothing Selected.");
        }
		else {
            for (int i = 0; i < selectedItemCount; i++) {
                System.out.println((i + 1) + ". " + selectedItems[i]);
            }
        }
    }
}


// Main class
class clothstore {
    static double totalprice = 0, totalprice1 = 0, totalprice2 = 0, totalprice3 = 0;
	static {
        System.out.println("Java Concepts Used in this Program:");
        System.out.println("1. Constructor");
        System.out.println("2. Classes and Array");
        System.out.println("3. Inheritance");
        System.out.println("4. Method Overloading");
        System.out.println("5. Method Overriding");
        System.out.println("6. Scanner Class");
        System.out.println("7. Error Handling and Input Validation");
        System.out.println("8. Looping Constructor");
	}
	static double balance = 10000;
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        ClothingCategory clothingCategory = new ClothingCategory(null, 0);
		System.out.println();
		System.out.print("Enter Your Name:");
        String name = sc.nextLine();

        // Mobile number verification
        while (!clothingCategory.verifyMobileNumber()) {
            System.out.println("Wrong Mobile Number!");
        }

        // Captcha verification
        while (!clothingCategory.verifyCaptcha()) {
            System.out.println("Wrong Captcha!!");
        }

        Topwear topwear = new Topwear(null, 0);
        Bottomwear bottomwear = new Bottomwear(null, 0);
        Footwear footwear = new Footwear(null, 0);
        boolean c = true;
        System.out.print("\nHii " + name + "\nWelcome!!" + "\n\n");
        while (c) {
            System.out.print("Enter \n1:Topwear.\n2:Bottomwear.\n3:Footwear.\n4:Payment .\n5.Know your Balance remaining. \n6.Exit Program.\nEnter Your Choice:");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    totalprice1 = topwear.topwear();
                    break;
                case 2:
                    totalprice2 = bottomwear.bottomwear();
                    break;
                case 3:
                    totalprice3 = footwear.footwear();
                    break;
                case 4:
                    System.out.println("\nYour Selected Items In Topwear:");
                    topwear.displaySelectedItems();  
                    System.out.println("\nYour Selected Items In Bottomwear:");
                    bottomwear.displaySelectedItems();  
                    System.out.println("\nYour Selected Items In Footwear:");
                    footwear.displaySelectedItems();  
                    System.out.println();
                    totalprice = totalprice1 + totalprice2 + totalprice3;
					if(totalprice>5000)
					{
						balance = topwear.payment(balance, totalprice,c);
					}
					else{
						balance = topwear.payment(balance, totalprice);
                    }
					totalprice = 0;
                    totalprice1 = 0;	
                    totalprice2 = 0;
                    totalprice3 = 0;
					//balance=10000;
                    topwear.purchasingprice = 0; // Reset purchasing price for Topwear
                    bottomwear.purchasingprice = 0; // Reset purchasing price for Bottomwear
                    footwear.purchasingprice = 0; // Reset purchasing price for Footwear
					System.out.println();
                    break;
                case 5:
                    System.out.println("Remaining Balance is " + balance + "\n");
                    break;
                case 6:
					System.out.println();
                    System.out.print("Thanks for Shopping.");
                    c = false;
                    break;
				default:
					System.out.println("Invalid input!!");
					System.out.println();
					break;
            }
			System.out.println();
        }
    }
}