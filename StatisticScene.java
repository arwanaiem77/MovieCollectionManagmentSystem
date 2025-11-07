package application;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class StatisticScene extends Pane {

	public StatisticScene(Stage primaryStage,Scene oldScene) {
		BorderPane bp =new BorderPane();
		ImageView genreImg=new ImageView(new Image("genre.png"));
		genreImg.setFitHeight(150);
		genreImg.setFitWidth(300);
		ImageView yearMaxImg=new ImageView(new Image("yearMax.png"));
		yearMaxImg.setFitHeight(150);
		yearMaxImg.setFitWidth(300);
		ImageView dImg=new ImageView(new Image("director.png"));
		dImg.setFitHeight(150);
		dImg.setFitWidth(300);
		ImageView yearMinImg=new ImageView(new Image("yearMin.png"));
		yearMinImg.setFitHeight(150);
		yearMinImg.setFitWidth(300);
		ImageView dMaxImg=new ImageView(new Image("dMax.png"));
		dMaxImg.setFitHeight(150);
		dMaxImg.setFitWidth(300);
		ImageView dMinImg=new ImageView(new Image("dMin.png"));
		dMinImg.setFitHeight(150);
		dMinImg.setFitWidth(300);
		ImageView specificYearImg=new ImageView(new Image("specificYear.png"));
		specificYearImg.setFitHeight(150);
		specificYearImg.setFitWidth(300);
		ImageView activeImg=new ImageView(new Image("check.png"));
		activeImg.setFitHeight(150);
		activeImg.setFitWidth(300);
		
		Button genre =new Button("",genreImg);
		genre.setPrefHeight(150);
		genre.setPrefWidth(300);
		Button yearMax =new Button("",yearMaxImg);
		yearMax.setPrefHeight(150);
		yearMax.setPrefWidth(300);
		Button director =new Button("",dImg);
		director.setPrefHeight(150);
		director.setPrefWidth(300);
		Button yearMin =new Button("",yearMinImg);
		yearMin.setPrefHeight(150);
		yearMin.setPrefWidth(300);	
		Button dMax =new Button("",dMaxImg);
		dMax.setPrefHeight(150);
		dMax.setPrefWidth(300);
		Button dMin =new Button("",dMinImg);
		dMin.setPrefHeight(150);
		dMin.setPrefWidth(300);
		Button specificYear =new Button("",specificYearImg);
		specificYear.setPrefHeight(150);
		specificYear.setPrefWidth(300);
		Button active =new Button("",activeImg);
		active.setPrefHeight(150);
		active.setPrefWidth(300);
		
		GridPane gp =new GridPane();
		gp.add(genre, 0, 0);
		gp.add(yearMax, 0, 1);
		gp.add(director, 1, 0);
		gp.add(yearMin, 1, 1);
		gp.add(specificYear, 2, 0);
		gp.add(dMax, 2, 1);
		gp.add(active, 3, 0);
		gp.add(dMin, 3, 1);
		gp.setAlignment(Pos.CENTER);
		
		bp.setCenter(gp);
		bp.setStyle("-fx-background-color: #43A76D;");
		Button back =new Button("Back");
		back.setStyle("-fx-background-color: #FFFBD6;");
		back.setOnAction(a ->{
			primaryStage.setScene(oldScene);		
			primaryStage.setFullScreen(true);
		});
		Scene scene =new Scene(bp,1100,700);
		primaryStage.setScene(scene);		
		primaryStage.setFullScreen(true);
		primaryStage.show();
		bp.setBottom(back);
		genre.setOnAction(a ->{
			Scene scenee =new Scene(new GenreScene(primaryStage,scene),1100,700);
		});
		director.setOnAction(a ->{
			Scene scenee =new Scene(new DirectorScene(primaryStage,scene),1100,700);
			
		});
		specificYear.setOnAction(a ->{
			Scene scenee =new Scene(new SpecificYear(primaryStage,scene),1100,700);

		});
		yearMax.setOnAction(a ->{
			Scene scenee =new Scene(new MaxYear(primaryStage,scene),1100,700);

		});
		yearMin.setOnAction(a ->{
			Scene scenee =new Scene(new MinYear(primaryStage,scene),1100,700);

		});
		dMax.setOnAction(a ->{
			Scene scenee =new Scene(new MaxDirectorSccene(primaryStage,scene),1100,700);

		});
		dMin.setOnAction(a ->{
			Scene scenee =new Scene(new MinDirectorScene(primaryStage,scene),1100,700);

		});
		active.setOnAction(a ->{
			Scene scenee =new Scene(new ActiveScene(primaryStage,scene),1100,700);

		});
		
	}
	

}