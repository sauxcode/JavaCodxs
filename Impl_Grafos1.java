

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Impl_Grafos1 {

	public static class Edge {
		private Node origin;
		private Node destination;
		private double distance;

		public Edge(Node origin, Node destination, double distance) {
			this.origin = origin;
			this.destination = destination;
			this.distance = distance;
		}

		public Node getOrigin() {
			return origin;
		}

		public void setOrigin(Node origin) {
			this.origin = origin;
		}

		public Node getDestination() {
			return destination;
		}

		public void setDestination(Node destination) {
			this.destination = destination;
		}

		public double getDistance() {
			return distance;
		}

		public void setDistance(double distance) {
			this.distance = distance;
		}

		@Override
		public String toString() {
			return "\n Edge [origin=" + origin.getCity() + ", destination=" + destination.getCity() + ", distance=" + distance + "]";
		}
	}

	public static class Node {
		private String city;
		private List<Edge> edges;

		public Node(String city) {
			this.city = city;
		}

		public String getCity() {
			return city;
		}

		public void setCity(String city) {
			this.city = city;
		}

		public List<Edge> getEdges() {
			return edges;
		}

		public void addEdge(Edge edge) {
			if (edges == null) {
				edges = new ArrayList<>();
			}
			edges.add(edge);
		}

		@Override
		public String toString() {
			return "\n \n Node [city=" + city + edges;//
		}
	}

	public static final class Graph {

		private List<Node> nodes;

		public void addNode(Node node) {
			if (nodes == null) {
				nodes = new ArrayList<>();
			}
			nodes.add(node);
		}

		public List<Node> getNodes() {
			return nodes;
		}

		@Override
		public String toString() {
			return " " + nodes;
		}

	}
    
	public static final class MapRepresentation {
		Scanner x = new Scanner(System.in);

		public Graph getCities() {
			Graph graph = null;
			boolean in = true;
			Node df = null, toluca = null, cuernavaca = null, puebla = null, tlaxcala = null;

			while(in) {
                System.out.println("--- 📊 Estructura de Datos TDA del tipo Grafo ---");
				System.out.print(" Seleccione: \n----------------------------------------\n (a) Crear un Grafo\n (n) Insertar Nodos\n (e) Insertar Aristas \n (v) Visualizar \n (d) Borrar el Grafo, (x) Salir \n----------------------------------------\n  \n");
				char input = x.next().charAt(0);

				switch(input) {

				case 'a':
					graph = new Graph();
					System.out.println(" [(✓) Creado exitosamente!]");
					break;
				case 'n':
					df = new Node("DF");
					toluca = new Node("Toluca");
					cuernavaca = new Node("Cuernavaca");
					puebla = new Node("Puebla");
					tlaxcala = new Node("Tlaxcala");
					if(graph != null) System.out.println(" [(✓) Agregado exitosamente!]");
					break;
				case 'e':
					df.addEdge(new Edge(df, toluca, 100));
					df.addEdge(new Edge(df, cuernavaca, 90));
					toluca.addEdge(new Edge(toluca, cuernavaca, 150));
					toluca.addEdge(new Edge(toluca, puebla, 350));
					toluca.addEdge(new Edge(toluca, tlaxcala, 340));
					cuernavaca.addEdge(new Edge(cuernavaca, puebla, 100));
					puebla.addEdge(new Edge(puebla, tlaxcala, 20));
					tlaxcala.addEdge(new Edge(tlaxcala, puebla, 20));
					if(graph != null) System.out.println(" [(✓) Agregado exitosamente!]");
					break;
				case 'v':
					if(graph != null){
					    System.out.println(" <= Menú Principal\n\n Seleccione: \n----------------------------------------\n (n) Visualizar Nodos\n (e) Visualizar Aristas\n (g) Visualizar Grafo ");
				    	char inV = x.next().charAt(0);
					    
					    graph.addNode(df);
				    	graph.addNode(toluca);
		            	graph.addNode(cuernavaca);
		            	graph.addNode(puebla);
		             	graph.addNode(tlaxcala);
					    
					    if(inV == 'n'){
					    graph.getNodes().forEach(System.out::println);
				    	}
				    	else if(inV == 'e'){
					    System.out.println(df + " " + toluca + cuernavaca + puebla + tlaxcala);
				    	}
			     		else if(inV == 'g'){
					    System.out.println(graph.toString());
				    	}
					}
					else{
					    System.out.println("\n [ ⚠ Primero debe crear un grafo (Opción a). ] \n");
					}
					break;
				case 'd':
					graph = null;
					System.out.println(" [(✓) Operación completada exitosamente!]");
					break;
				case 'x':
					in = false;
					break;
				default:
					System.out.println("(X)");
				}
			}
			return graph;//null 
		}
	}
	
	public static void main(String[] args) {
		//Graph graph = getCities();
		MapRepresentation grafo = new MapRepresentation();
		Graph Grafo1 = grafo.getCities();
		System.out.println(Grafo1);
	}

	
    
  /*public static final class MapRepresentation {

    public Graph getCities() {

        Node df = new Node("DF");
        Node toluca = new Node("Toluca");
        Node cuernavaca = new Node("Cuernavaca");
        Node puebla = new Node("Puebla");
        Node tlaxcala = new Node("Tlaxcala");
        
        df.addEdge(new Edge(df, toluca, 100));
        df.addEdge(new Edge(df, cuernavaca, 90));
        
        toluca.addEdge(new Edge(toluca, cuernavaca, 150));
        toluca.addEdge(new Edge(toluca, puebla, 350));
        toluca.addEdge(new Edge(toluca, tlaxcala, 340));

        cuernavaca.addEdge(new Edge(cuernavaca, puebla, 100));

        puebla.addEdge(new Edge(puebla, tlaxcala, 20));

        tlaxcala.addEdge(new Edge(tlaxcala, puebla, 20));
        
        Graph graph = new Graph();
        graph.addNode(df);
        graph.addNode(toluca);
        graph.addNode(cuernavaca);
        graph.addNode(puebla);
        graph.addNode(tlaxcala);

        return graph;
    }
    }*/
    
    /*

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Graph grf = null; 
        //int opcion = -1; 
        char input = 'o';
        boolean out = false;
        Node df = null, toluca = null, cuernavaca = null, puebla = null, tlaxcala = null;
        System.out.println("--- 📊 Estructura de Datos TDA del tipo Grafo ---");
        while (!out) {
            System.out.print(" Seleccione: \n----------------------------------------\n (a) Crear un Grafo\n (n) Insertar Nodos\n (e) Insertar Aristas \n (v) Visualizar \n (d) Borrar el Grafo, (x) Salir \n----------------------------------------\n  \n");
            if (!sc.hasNextInt()) {//nextInt
                input = sc.next().charAt(0);
                //opcion = scanner.nextInt();
                sc.nextLine(); 
            } else {
                System.out.println("\n[ (X) Error: Entrada no válida. Por favor, ingrese un número. ]");
                sc.next(); 
                continue; 
            }
            switch (input) {
                case 'a':
                    grf = new Graph();//getCities
                    System.out.println("\n [(✓) grafo creado exitosamente con 5 nodos y 6 aristas. ]");
                    break;
                case 'n':
                    if (grf != null) {
                        df = new Node("DF");
                        toluca = new Node("Toluca");
                        cuernavaca = new Node("Cuernavaca");
                        puebla = new Node("Puebla");
                        tlaxcala = new Node("Tlaxcala");
                        
                        grf.addNode(df);
                        grf.addNode(toluca);
                        grf.addNode(cuernavaca);
                        grf.addNode(puebla);
                        grf.addNode(tlaxcala);
                        System.out.println("[ (✓) Operación exitosa! ]");
                    } else {
                        System.out.println("[ ⚠ Primero debe crear un grafo (Opción 1).");
                    }
                    break;
                case 'e':
                    //System.out.println("ℹ Esta opción requeriría más lógica de entrada (origen, destino, peso).");
                    df.addEdge(new Edge(df, toluca, 100));
                    df.addEdge(new Edge(df, cuernavaca, 90));
                    toluca.addEdge(new Edge(toluca, cuernavaca, 150));
                    toluca.addEdge(new Edge(toluca, puebla, 350));
                    toluca.addEdge(new Edge(toluca, tlaxcala, 340));
                    cuernavaca.addEdge(new Edge(cuernavaca, puebla, 100));
                    puebla.addEdge(new Edge(puebla, tlaxcala, 20));
                    tlaxcala.addEdge(new Edge(tlaxcala, puebla, 20));
                    System.out.println("[ (✓) Operación exitosa! ]");
                    break;
                    
                case 'v':
                    System.out.println(" <= Menú Principal\n\n Seleccione: \n----------------------------------------\n (n) Visualizar Nodos\n (e) Visualizar Aristas\n (g) Visualizar Grafo ");
					char inV = sc.next().charAt(0);
					
					if(inV == 'n'){
					    if (grf != null) {
                            System.out.println("\n--- Nodos del Grafo ---");
                            grf.getNodes().forEach(System.out::println);
                           System.out.println("Implementar lógica para listar los nodos.");
                        } else {
                           System.out.println("[ ⚠ Primero debe crear un grafo (Opción 1). ]");
                        }
					}
					else if(inV == 'e'){
					    System.out.println(df + " " + toluca + cuernavaca + puebla + tlaxcala);
					}
					else if(inV == 'g'){
					    if (grf != null) {
                            System.out.println("\n--- Visualización General del Grafo ---");
                            System.out.println(grf.toString());
                            System.out.println("Implementar método de visualización completa.");
                        } else {
                            System.out.println("[ ⚠ Primero debe crear un grafo (Opción 1). ]");
                        }
					}
					break;
                case 'd':
                    grf = null; 
                    System.out.println("\n [(✓) 👋 Grafo borrado. ");
                    break;
                    
                case 'x':
                    out = true;
                    System.out.println("[([|]) Saliendo del programa. ¡Adiós! ]");
                    break;
                    
                default:
                    System.out.println("\n [ ⚠ Opción no reconocida. Por favor, elija  las opciones disponibles ]");
            }
        }
        sc.close();
    }*/
}


