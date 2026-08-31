package org.example.digitalcontentmanagementsystem.designPattern.state;

public class Management {
    private State state;

    public Management() {

    }
    public void changeState(State state){
        this.state=state;
    }
}
