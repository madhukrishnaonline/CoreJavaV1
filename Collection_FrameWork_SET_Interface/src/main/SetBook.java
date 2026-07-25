package main;

import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.Spliterator;
import java.util.TreeSet;

import test.BookDetails;

public class SetBook {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String name = null;
		Set<BookDetails> st = null;
		try (sc;) {
			try {
				while (true) {
					System.out.println("===Implementations of Set Interface===");
					System.out.println("Select the Implementation :: ");
					System.out.println("1.HashSet<E>\n2.LinkedHashSet<E>\n3.TreeSet<E>\n4.Exit");
					switch (Integer.parseInt(sc.nextLine())) {
					case 1:
						st = new HashSet<BookDetails>();
						name = "HashSet<E>";
						break;
					case 2:
						st = new LinkedHashSet<BookDetails>();
						name = "LinkedHashSet<E>";
						break;
					case 3:
						st = new TreeSet<BookDetails>();
						name = "TreeSet<E>";
						break;
					case 4:
						System.out.println("Program Terminated....");
						System.exit(0);
						break;
					default:
						System.out.println("Invalid Selection.....");
						break;
					}// end of switch
					System.out.println("****Operations on " + name + "****");
					mk: while (true) {
						System.out.println("Select Choice :: ");
						System.out.println("1.add Book\n2.remove Book\n3.Check Book\n4.Show Books\n5.exit");
						switch (Integer.parseInt(sc.nextLine())) {
						case 1:
							System.out.println("Enter The Book Details :: ");
							System.out.println("Enter the Book Id :: ");
							String bId = sc.nextLine();
							System.out.println("Enter the Book Name :: ");
							String bName = sc.nextLine();
							System.out.println("Enter the Author Name :: ");
							String bAuthor = sc.nextLine();
							System.out.println("Enter the Book Price :: ");
							Float bPrice = Float.parseFloat(sc.nextLine());
							st.add(new BookDetails(bId, bName, bAuthor, bPrice));
							System.out.println("The Book Details Added......");
							break;
						case 2:
							if (st.isEmpty()) {
								System.out.println("Set is Empty....");
							} // end of if
							else {
								System.out.println("Enter the Book to be Remove :: ");
								String name1 = sc.nextLine();
								boolean p = false;
								Iterator<BookDetails> it = st.iterator();
								while (it.hasNext()) {
									BookDetails bd = (BookDetails) it.next();
									if (bd.bName.equals(name1)) {
										p = true;
										st.remove(bd);
										System.out.println("Book Removed Successfully....." + name1);
										break;
									} // end of if
								} // end of while
								if (!p) {
									System.out.println("Book Not Found....." + name1);
								}
							} // end of else
							break;
						case 3:
							if (st.isEmpty()) {
								System.out.println("No Books Available.....");
							} // end of if
							else {
								System.out.println("Enter the Book To Retrive :: ");
								String name2 = sc.nextLine();
								boolean p = false;
								Iterator<BookDetails> it2 = st.iterator();
								while (it2.hasNext()) {
									BookDetails bd = (BookDetails) it2.next();
									if (bd.bName.equals(name2)) {
										p = true;
										st.contains(bd);
										System.out.println("Book Available....");
									} // end of if
								} // end of loop
								if (!p) {
									System.out.println("Book Not Available....");
								} // end of if
							} // end of else
							break;
						case 4:
							if (st.isEmpty()) {
								System.out.println("No Books Available.....");
							} else {
								System.out.println("==========Book Details==========");
								System.out.println("*****forEach()*****");
								st.forEach((f) -> {
									System.out.println(f);
								});
								System.out.println("*****Iterator(old)*****");
								Iterator<BookDetails> it = st.iterator();
								while (it.hasNext()) {
									System.out.println(it.next());
								} // loop
								System.out.println("*****Iterator(Java 8)*****");
								Iterator<BookDetails> it2 = st.iterator();
								it2.forEachRemaining((fer) -> {
									System.out.println(fer);
								});
								System.out.println("*****Spliterator*****");
								Spliterator<BookDetails> sp = st.spliterator();
								sp.forEachRemaining((fer1) -> {
									System.out.println(fer1);
								});
							} // end of else
							break;
						case 5:
							System.out.println("Operations On " + name + "has been Stooped....");
							break mk;
						default:
							System.out.println("Invalid Choioce....");
							break mk;
						}// end of switch
					} // end of loop
				} // end of while
			} // end of try
			catch (InputMismatchException ime) {
				System.out.println("Enter Integer Values Only....");
			} // end of catch
		} // end of try-with-resource
	}// Main
}// OuterClass
