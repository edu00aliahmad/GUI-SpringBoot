package com.ovonover.GUI_SpringBoot;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

public class JFXWindow extends Application
{
    private ConfigurableApplicationContext cnt;

    @Override
    public void init()
    {
        SpringApplication.run(GuiSpringBootApplication.class);
    }

    @Override
    public void start(Stage stage)
    {
        Label label = new Label("My Label");
        Label label2 = new Label("My Label2");
        Label label3 = new Label("My Label3");
//        StackPane r = new StackPane();
        HBox r = new HBox();
        r.getChildren().addAll(label, label2, label3);
        Scene scene = new Scene(r, 700, 700);
        stage.setTitle("My Window");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop()
    {
        cnt.close();
    }

}
