package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class MainScene extends HBox{
	


	public MainScene(Stage primaryStage) {
		
		HBox hb =new HBox(100);// important to add it to the scene.
		hb.setPadding(new Insets(50,50,50,50));
	//	hb.setAlignment(Pos.CENTER);
		
		
		ImageView mainPhoto =new ImageView(new Image("movie.png"));
		mainPhoto.setFitHeight(600);
		mainPhoto.setFitWidth(600);	
		ImageView addImg=new ImageView(new Image("add.png"));
		addImg.setFitHeight(150);
		addImg.setFitWidth(300);
		ImageView searchImg=new ImageView(new Image("search.png"));
		searchImg.setFitHeight(150);
		searchImg.setFitWidth(300);
		ImageView staticImg=new ImageView(new Image("stat.png"));
		staticImg.setFitHeight(150);
		staticImg.setFitWidth(300);	
		ImageView deleteImg=new ImageView(new Image("delete.png"));
		deleteImg.setFitHeight(150);
		deleteImg.setFitWidth(300);
		
		Button add =new Button("",addImg);
		add.setPrefHeight(150);
		add.setPrefWidth(300);
		Button search =new Button("",searchImg);
		search.setPrefHeight(150);
		search.setPrefWidth(300);
	
		Button stat =new Button("",staticImg);
		stat.setPrefHeight(150);
		stat.setPrefWidth(300);
	
		Button delete =new Button("",deleteImg);
		delete.setPrefHeight(150);
		delete.setPrefWidth(300);
		
		GridPane gp =new GridPane();
		gp.add(add, 800, 100);
		gp.add(search, 900, 100);
		gp.add(stat, 900, 200);
		gp.add(delete, 800, 200);
		gp.setAlignment(Pos.CENTER);
	
		
		hb.getChildren().addAll(mainPhoto,gp);
		hb.setStyle("-fx-background-color: #43A76D;");
		Scene scene =new Scene(hb,1100,700);
		primaryStage.setScene(scene);			
		primaryStage.setFullScreen(true);
		primaryStage.show();
		HBox.setMargin(mainPhoto, new Insets(0, 80, 0, 0)); // 80 بكسل من اليمين


		add.setOnAction(a ->{
			Scene scenee =new Scene(new InsertMovie(primaryStage,scene),1100,700);
		
		});
		search.setOnAction(a ->{
			Scene scenee =new Scene(new SearchMovieMain(primaryStage,scene),1100,700);

		});

		stat.setOnAction(a ->{
			Scene scenee =new Scene(new StatisticScene(primaryStage,scene),1100,700);
		});

		delete.setOnAction(a ->{
			Scene scenee =new Scene(new DeleteMovie(primaryStage,scene),1100,700);

		});
	
	}

}