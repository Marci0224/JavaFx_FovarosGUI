package com.example.fovarosgui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class HelloController {
    @FXML private TextField tfFovaros, tfFoLakos;
    @FXML private ListView<String>lvLista;

    public class Fovaros{
        String orszag;
        String rov;
        int lakos;
        String varos;
        int foLakos;

        public Fovaros(String sor){
            String [] s=sor.split(";");
            orszag=s[0];
            rov =s[1];
            lakos =Integer.parseInt(s[2]);
            varos=s[3];
            foLakos =Integer.parseInt(s[4]);
        }
    }

    private ArrayList<Fovaros> fovarosok=new ArrayList<>();

    private FileChooser fc = new FileChooser();

    public void initialize(){
        fc.setInitialDirectory(new File("./"));
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV fájlok", "*.csv"));
    }

    @FXML private void onClickGetAdatok(){
        int i=lvLista.getSelectionModel().getSelectedIndex();
        if(i!=-1){
            tfFovaros.setText(fovarosok.get(i).varos);
            tfFoLakos.setText(String.format("%,3d fő",fovarosok.get(i).foLakos));
        }
    }

    @FXML private void onClickOpen(){
        lvLista.getItems().clear();
        File fbe = fc.showOpenDialog(lvLista.getScene().getWindow());
        betolt(fbe);
        for(Fovaros f:fovarosok){
            lvLista.getItems().add(String.format("%s (%,3d fő): %s",f.orszag,f.lakos,f.rov));
        }
    }

    @FXML private void onClickExit(){
        Platform.exit();
    }

    @FXML private void onClickNevjegy(){
        Alert info=new Alert(Alert.AlertType.INFORMATION);
        info.setTitle("Névjegy");
        info.setHeaderText(null);
        info.setContentText("Fővárosok v1.0.0\n(C) Kandó");
        info.showAndWait();
    }



    public void betolt(File fajl){
        Scanner be=null;
        try {
            be=new Scanner(fajl,"utf-8");
            be.nextLine();
            while (be.hasNextLine()){
                fovarosok.add(new Fovaros(be.nextLine()));
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            if(be!=null) be.close();
        }

    }


}