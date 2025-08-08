package Ex01;

import java.util.List;
import java.util.ArrayList;

public class Produto {
    protected int unique_code;
    protected String description;
    protected double initial_price;
    protected Estado state;
    protected List<Observer> observers;
    protected Boolean licitado;

    public Produto(int unique_code, String description, double initial_price) {
        this.unique_code = unique_code;
        this.description = description;
        this.initial_price = initial_price;
        this.state = new EmStock();
        this.observers = new ArrayList<>();
        this.licitado = false;
    }

    public int getUnique_code() {
        return unique_code;
    }

    public void setUnique_code(int unique_code) {
        this.unique_code = unique_code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getInitial_price() {
        return initial_price;
    }

    public void setInitial_price(double initial_price) {
        this.initial_price = initial_price;
    }

    public Estado getState() {
        return state;
    }

    public void setState(Estado state) {
        this.state = state;
    }

    public List<Observer> getObservers() {
        return observers;
    }

    public void setObservers(List<Observer> observers) {
        this.observers = observers;
    }

    public Boolean getLicitado() {
        return licitado;
    }

    public void setLicitado(Boolean licitado) {
        this.licitado = licitado;
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (Observer observer : this.observers) {
            observer.update(this);
        }
    }

    public void licitar (double valor) {
        if (this.licitado) {
            System.out.println("O produto " + getDescription() + " foi licitado por " + valor + " euros.");
            this.initial_price = valor;
            return;
        }
        this.licitado = true;
        this.initial_price = valor;
    }

    public void leilaoStarted() {
        this.state.startLeilao(this);
    }
}
