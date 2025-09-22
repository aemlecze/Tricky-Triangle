package pegger;
import java.util.*;

public class pegging<E> {
	
	public final class Tree {
		  public static final class Node {
		    public final int[] id;               
		    private Node parent;                 
		    private final List<Node> children;   

		    private Node(int[] id, Node parent) {
		      this.id = Arrays.copyOf(id, id.length);  
		      this.parent = parent;
		      this.children = new ArrayList<>();
		    }
		    
		    public Node parent() {
		    	return parent; 
		    }
		  }
		  
		  

		  private final List<Node> nodes = new ArrayList<>();
		  private Node root;

		  public Node createRoot(int[] rootId) {
		    if (root != null) throw new IllegalStateException("Root already exists");
		    Node r = new Node(rootId, null);
		    nodes.add(r);
		    root = r;
		    return r;
		  }

		  
		  public Node get(int[] id) {
			 for (Node n : nodes) {
				 if (Arrays.equals(n.id, id)) {
					 return n;
				 }
			 }
			return null;
		  }
		  
		  public Node addChild(Node parent, int[] childId) {
		    Node c = new Node(childId, parent);
		    parent.children.add(c);
		    nodes.add(c);
		    return c;
		  }

		  
		  public Node root() { 
			  return root; 
		  }
		}
	

	
	Tree tree = new Tree();
	
	//get the starting position and array
	public int[] getStart(int a) {
		int[] array = new int[15];
		for (int i = 0; i < 15; i++) {
			if (i == a) {
				array[i] = 0;
			}
			else {
			array[i] = 1;
			}
		}
		return array;
	}
	
	//calculate the new array according to the move
	public int[] move(int[] a, int i, int b, int c) {
		int[] n = a.clone();
		n[i] = 0;
		n[b] = 0;
		n[c] = 1;
		return n;
	}
	
	//return a list of the new arrays that can happen
	public List<int[]> canMove(int[] a) {
		List<int[]> moves = new ArrayList<>();
		
		for (int i = 0; i < 15; i++) {
			if (a[i] == 0) {
				continue;
			}
			 switch (i) {
             case 0:
                 if (a[5] == 1 && a[9] == 0) moves.add(move(a, i, 5, 9));
                 if (a[1] == 1 && a[2] == 0) moves.add(move(a, i, 1, 2));
                 break;

             case 1:
                 if (a[6] == 1 && a[10] == 0) moves.add(move(a, i, 6, 10));
                 if (a[2] == 1 && a[3] == 0)  moves.add(move(a, i, 2, 3));
                 break;

             case 2:
                 if (a[6] == 1 && a[9] == 0)  moves.add(move(a, i, 6, 9));
                 if (a[7] == 1 && a[11] == 0) moves.add(move(a, i, 7, 11));
                 if (a[1] == 1 && a[0] == 0)  moves.add(move(a, i, 1, 0));
                 if (a[3] == 1 && a[4] == 0)  moves.add(move(a, i, 3, 4));
                 break;

             case 3:
                 if (a[7] == 1 && a[10] == 0) moves.add(move(a, i, 7, 10));
                 if (a[2] == 1 && a[1] == 0)  moves.add(move(a, i, 2, 1));
                 break;

             case 4:
                 if (a[8] == 1 && a[11] == 0) moves.add(move(a, i, 8, 11));
                 if (a[3] == 1 && a[2] == 0)  moves.add(move(a, i, 3, 2));
                 break;

             case 5:
                 if (a[9] == 1 && a[12] == 0) moves.add(move(a, i, 9, 12));
                 if (a[6] == 1 && a[7] == 0)  moves.add(move(a, i, 6, 7));
                 break;

             case 6:
                 if (a[10] == 1 && a[13] == 0) moves.add(move(a, i, 10, 13));
                 if (a[7] == 1 && a[8] == 0)   moves.add(move(a, i, 7, 8));
                 break;

             case 7:
                 if (a[10] == 1 && a[12] == 0) moves.add(move(a, i, 10, 12));
                 if (a[6] == 1 && a[5] == 0)   moves.add(move(a, i, 6, 5));
                 break;

             case 8:
                 if (a[11] == 1 && a[13] == 0) moves.add(move(a, i, 11, 13));
                 if (a[7] == 1 && a[6] == 0)   moves.add(move(a, i, 7, 6));
                 break;

             case 9:
                 if (a[12] == 1 && a[14] == 0) moves.add(move(a, i, 12, 14));
                 if (a[10] == 1 && a[11] == 0) moves.add(move(a, i, 10, 11));
                 if (a[5] == 1 && a[0] == 0)   moves.add(move(a, i, 5, 0));
                 if (a[6] == 1 && a[2] == 0)   moves.add(move(a, i, 6, 2));
                 break;

             case 10:
                 if (a[6] == 1 && a[1] == 0)   moves.add(move(a, i, 6, 1));
                 if (a[7] == 1 && a[3] == 0)   moves.add(move(a, i, 7, 3));
                 break;

             case 11:
                 if (a[13] == 1 && a[14] == 0) moves.add(move(a, i, 13, 14));
                 if (a[10] == 1 && a[9] == 0)  moves.add(move(a, i, 10, 9));
                 if (a[7] == 1 && a[2] == 0)   moves.add(move(a, i, 7, 2));
                 if (a[8] == 1 && a[4] == 0)   moves.add(move(a, i, 8, 4));
                 break;

             case 12:
                 if (a[9] == 1 && a[5] == 0)   moves.add(move(a, i, 9, 5));
                 if (a[10] == 1 && a[7] == 0)  moves.add(move(a, i, 10, 7));
                 break;

             case 13:
                 if (a[10] == 1 && a[6] == 0)  moves.add(move(a, i, 10, 6));
                 if (a[11] == 1 && a[8] == 0)  moves.add(move(a, i, 11, 8));
                 break;

             case 14:
                 if (a[12] == 1 && a[9] == 0)  moves.add(move(a, i, 12, 9));
                 if (a[13] == 1 && a[11] == 0) moves.add(move(a, i, 13, 11));
                 break;
			 }
		}
		return moves;
	}
	
	//check if over
	public boolean check(int[] a) {
		int count = 0;
		for (int i = 0; i < 15; i++) {
			if (a[i] == 1) {
				count++;
			}
		}
		return count == 1;
	}
	
	
	
	//create memo
	public void peg(int[] a) {
	    if (tree.root() == null) {
	        tree.createRoot(a);
	    }
	   peg(a, new HashSet<>());
	}

	
	
	//recursively find all solutions
	int i = 0;
	List<List<int[]>> solved = new ArrayList<>();
	private void peg(int[] a, Set<String> memo) {
	    if (check(a)) {
	    	Tree.Node n = tree.get(a);
	    	List<int[]> solvedSet = new ArrayList<>();
	    	while (n.parent() != null) {
	    		solvedSet.add(n.id);
	    		n = n.parent();
	    	}
	    	solvedSet.add(tree.root().id);
	    	Collections.reverse(solvedSet);
	    	solved.add(solvedSet);
	        return;
	    }
	    String key = Arrays.toString(a);
	    //if key already there skip
	    if (!memo.add(key)) {
	        return;
	    }

	    Tree.Node parentNode = tree.get(a);
	    if (parentNode == null) {
	        throw new IllegalStateException("Parent node missing for state: " + key);
	    }
	    List<int[]> moves = canMove(a);
	    for (int[] b : moves) {
	    	tree.addChild(parentNode, b);
	        peg(b, memo);
	    }
	}
	
	
	//return all solution sets
	public List<List<int[]>> getSolutions() {
		return solved;
	}
	
	//make it a triangle
	public void toString(int[] i) {
		char[] x = new char[i.length];
		for (int j = 0; j < i.length; j++) {
			if (i[j] == 0) {
				x[j] = 'O';
			}
			else {
				x[j] = 'X';
			}
		}
		System.out.println("    " + x[i.length - 1]);
		System.out.println("   " + x[i.length - 3] + " " + x[i.length - 2]);
		System.out.println("  " + x[i.length - 6] + " " + x[i.length - 5] + " " + x[i.length - 4]);
		System.out.println(" " + x[i.length - 10] + " " + x[i.length - 9] + " " + x[i.length - 8] + " " + x[i.length - 7]);
		System.out.println(x[0] + " " + x[1] + " " + x[2] + " " + x[3] + " " + x[4]);
		
		/*			 X
		 *          X O
		 * 		   X O X
		 *        X O X X 
		 *       X O X X O
		 */
	}
	
	//example with numbers
	public void exampleToString(int[] i) {

		System.out.println("      " + i[i.length - 1]);
		System.out.println("    " + i[i.length - 3] + "  " + i[i.length - 2]);
		System.out.println("   " + i[i.length - 6] + "  " + i[i.length - 5] + "  " + i[i.length - 4]);
		System.out.println("  " + i[i.length - 10] + "  " + i[i.length - 9] + "  " + i[i.length - 8] + "  " + i[i.length - 7]);
		System.out.println(i[0] + "  " + i[1] + "  " + i[2] + "  " + i[3] + "  " + i[4]);
	}
	
	
	
	//user input and perform
	public static void main (String[] args) {
		pegging peg = new pegging();
		Scanner scan = new Scanner(System.in);
		int[] example = new int[15];
		for (int i = 0; i < 15; i++) {
			example[i] = i;
		}
		
		System.out.println("Which peg is missing?");
		System.out.println("Example array for context: ");
		peg.exampleToString(example);
		int start = scan.nextInt();
		if (start < 0 || start > 14) {
			System.out.println("bruh");
			System.exit(0);
		}
		int[] array = peg.getStart(start);
		peg.peg(array);
		List<List<int[]>> sets = peg.getSolutions();
		int solutions = sets.size();
		System.out.println("There are " + solutions + " solutions... which one would you like to see?");
		int s = scan.nextInt();
		if (s < 0 || s > 8) {
			System.out.println("bruh");
			System.exit(0);
		}
		List<int[]> firstSolved = sets.get(s - 1);
		for (int[] x : firstSolved) {
			peg.toString(x);
			System.out.println("\n");
		}
		scan.close();
	}
}
