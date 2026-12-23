package generico;

// Classe genérica simples, que guarda um objeto do tipo T
public class Sample<T> {

    private T data;

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
