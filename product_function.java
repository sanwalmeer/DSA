// package DSA;

// public class product_function {
// product[] pArray = new product[10];
// int position;

// public void addprdouctEnd(int idd, String name, float p, int q) {
// if (position < pArray.length) {
// product pf = new product();
// pf.id = idd;
// pf.name = name;
// pf.price = p;
// pf.quantity = q;
// pArray[position] = pf;
// position++;

// } else {
// System.out.println("Array is full");
// }
// }

// public void addProductAtStart(int idd, String name, float p, int q) {
// for (int i = position; i > 0; i--) {
// pArray[i] = pArray[i - 1];
// }
// product pf1 = new product();
// pf1.id = idd;
// pf1.name = name;
// pf1.price = p;
// pf1.quantity = q;
// pArray[0] = pf1;
// position++;
// }

// public void display() {
// for (int i = 0; i < position; i++) {
// System.out.println("Name " + pArray[i].name);
// System.out.println("ID " + pArray[i].id);
// System.out.println("Price " + pArray[i].price);
// System.out.println("Quantity " + pArray[i].quantity);
// }
// }

// public int searchByName(String Nametosearch) {
// for (int i = 0; i < position; i++) {
// if (pArray[i].name.equals(Nametosearch)) {
// return i;
// }
// }
// return -1;
// }

// public void deletebyName(String v) {
// int indx = searchByName(v);
// for (int i = indx; i < position - 1; i++) {
// pArray[i] = pArray[i + 1];
// }
// position--;

// }

// public void updateByName(String oldName, int id, String newName, float
// Newprice, int newQuantity) {
// int indx = searchByName(oldName);
// pArray[indx].id = id;
// pArray[indx].name = newName;
// pArray[indx].price = Newprice;
// pArray[indx].quantity = newQuantity;

// }

// public static void main(String[] args) {
// product_function p = new product_function();
// p.addprdouctEnd(23, "Ali", 230, 2);
// System.out.println();
// p.addprdouctEnd(24, "Asad", 270, 3);
// System.out.println();
// p.addprdouctEnd(25, "Hamza", 271, 7);
// p.searchByName("Asad");
// p.display();
// p.deletebyName("Hamza");
// System.out.println("After deleting the record updated Array is this ");
// p.display();
// p.updateByName("Ali", 00156, "Sanwal", 200, 132);
// p.display();
// p.addProductAtStart(1, "Table", 2040, 2);
// System.out.println("After completing Insert at start record");
// p.display();
// }
// }
