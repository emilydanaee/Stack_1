import java.util.Stack;

public class Pila {
    private Stack<Publication> pila;

    public Pila(){
        pila = new Stack<Publication>();
    }

    public boolean estaVacia(){
        return pila.isEmpty();
    }

    public void push(Publication p){
        pila.push(p);
    }

    public Publication pop()throws Exception{
        if(estaVacia()){
            throw new Exception("Pila vacia");
        }
        return pila.pop();
    }

    public Publication peek() throws Exception {
        if(estaVacia()){
            throw new Exception("Pila sin elementos");
        }
        return pila.peek();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for(int i = pila.size()-1; i >= 0; i--){
            sb.append(pila.get(i).toString());
        }
        return "Pila\n" +sb.toString();
    }
}
