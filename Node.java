import java.util.Optional;
import java.util.Scanner;

public class Node {
	private Integer value;
	private Node left;
	private Node right;

	public Node(Integer value) {
		this.value = value;
	}

	public Integer getValue() {
		return value;
	}

	public void setValue(Integer value) {
		this.value = value;
	}

	public Node getLeft() {
		return left;
	}

	public void setLeft(Node left) {
		this.left = left;
	}

	public Node getRight() {
		return right;
	}

	public void setRight(Node right) {
		this.right = right;
	}

	public void add(Integer value) {
		if (value < this.value) {
			if (left != null) {
				left.add(value);
			} else {
				left = new Node(value);
			}
		} else {
			if (right != null) {
				right.add(value);
			} else {
				right = new Node(value);
			}
		}
	}

	public Optional<Node> find(Integer value) {
		if (value == this.value) {
			return Optional.of(this);
		} else if (value < this.value) {
			if (this.left != null) {
				return this.left.find(value);
			} else {
				return Optional.empty();
			}
		} else {
			if (this.right != null) {
				return this.right.find(value);
			} else {
				return Optional.empty();
			}
		}
	}

	public void printInOrder() {
		if (left != null) {
			left.printInOrder();
		}
		System.out.println(value);
		if (right != null) {
			right.printInOrder();
		}
	}

	public void printPreOrder() {
		System.out.println(value);
		if (left != null) {
			left.printPreOrder();
		}
		if (right != null) {
			right.printPreOrder();
		}
	}

	public void printPosOrder() {
		if (left != null) {
			left.printPreOrder();
		}
		if (right != null) {
			right.printPreOrder();
		}
		System.out.println(value);
	}

	@Override
	public String toString() {
		return "Node [value=" + value + ", left=" + left + ", right=" + right + "]";
	}

	public static void interFaCe() {
		System.out.println("\n  Menu principal (Threeholder lite v.0.10.) \n------------------------------------------");
		System.out.print("(A). Crear estructura \n(B). Crear/Insertar elementos en nodos \n(C). Buscar elemento. \n(D). Mostrar como: \n(E). Eliminar Estructura.\n------------------------------------------\n (X) Salir. \n \n(?) = ");
	}

	public static void main(String[] args) {
		Scanner sx = new Scanner(System.in);
		char op = 'o';
		Node root = null;
		while (op != 'X') {
			interFaCe();
			op = sx.next().charAt(0);
			
			if(op =='A') {
			    System.out.print("Creando estructura...\n------------------------------------------\n ");
			    root = new Node(0);
			    System.out.println("[ (✓) La estructura fue creada! ]");
			}
			else if(op =='B') {
				System.out.print("Crear e insertar elementos en nodos\n------------------------------------------\n especifique tamaño: ");
				int sz = sx.nextInt();
				
				for(int a = 0; a < sz; a++){
				    System.out.print("Elemento [" + (a+1) + "]: > ");
				    int d = sx.nextInt();
				    root.add(d);
				}				//root.add(15);	root.add(8);

			} else if(op=='C') {
				System.out.print("Buscar elemento\n------------------------------------------\n Elemento?: ");
				int e = sx.nextInt();
				
				Optional<Node> result = root.find(e);
				if (result.isPresent()) {
					System.out.println(result.get());
				} else {
					System.out.println("[ (!) Value not found ]");
				}
				
				/*result = root.find(8);
				if (result.isPresent()) {
					System.out.println(result.get());
				} else {
					System.out.println("Value not found");
				}*/
			} else if(op=='D') {
			    System.out.print("Mostrar como:\n------------------------------------------\n (1). En orden [In-Order] \n (2). Pre Orden [Pre-Order] \n (3). Post Orden [Post-Order] \n------------------------------------------\n \n (?): ");
                int shw = sx.nextInt();
                
                switch(shw){
                    case 1:
                        System.out.println("Print in order");
			          	root.printInOrder();
			          	break;
			          	
			        case 2:
			            System.out.println("Print pos order");
				        root.printPosOrder();
				        break;
				        
				    case 3:
				        System.out.println("Print pre order");
				        root.printPreOrder();
				        break;
				        
				    default:
				        System.out.print("[(X) Sorry, that 'order type' is not available!]");
                }
			} else if(op == 'E') {
			    System.out.print("Eliminar estructura \n------------------------------------------\n Esta seguro?:(S/n) ");
			    char desc = sx.next().charAt(0);
			    
			    if(desc == 'n') op = 'o';
			    else{
			        root = null;
			        System.out.println("[(✓) La raiz ha sido borrada exitosamente] ");
			    }
			}
			else if(op == 'X'){
			    System.out.print("Salir\n------------------------------------------\n Seguro esta?: (S/n) ");
			    char desc = sx.next().charAt(0);
			    
			    if(desc == 'n') op = 'o';
			    else if(desc == 'S'){
			        root = null;
			        System.out.print(" [|] Bye...");
			    }
			}
		}
		sx.close();
	}
}
// TODO code application logic here