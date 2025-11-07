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

public class SearchMovieMain extends Pane {

	public SearchMovieMain(Stage primaryStage,Scene oldScene) {
		BorderPane bp =new BorderPane();
		ImageView searchByKeyTitleImg=new ImageView(new Image("ktitle.png"));
		searchByKeyTitleImg.setFitHeight(150);
		searchByKeyTitleImg.setFitWidth(300);
		ImageView searchByKeyAuthorImg=new ImageView(new Image("kauthor.png"));
		searchByKeyAuthorImg.setFitHeight(150);
		searchByKeyAuthorImg.setFitWidth(300);
		ImageView searchByMovieIDImg=new ImageView(new Image("id.png"));
		searchByMovieIDImg.setFitHeight(150);
		searchByMovieIDImg.setFitWidth(300);
		ImageView searchByTitleImg=new ImageView(new Image("title.png"));
		searchByTitleImg.setFitHeight(150);
		searchByTitleImg.setFitWidth(300);
		
		Button searchByKeyTitle =new Button("",searchByKeyTitleImg);
		searchByKeyTitle.setPrefHeight(150);
		searchByKeyTitle.setPrefWidth(300);
		Button searchByKeyAuthor =new Button("",searchByKeyAuthorImg);
		searchByKeyAuthor.setPrefHeight(150);
		searchByKeyAuthor.setPrefWidth(300);
		Button searchMovieID =new Button("",searchByMovieIDImg);
		searchMovieID.setPrefHeight(150);
		searchMovieID.setPrefWidth(300);
		Button searchByTitle =new Button("",searchByTitleImg);
		searchByTitle.setPrefHeight(150);
		searchByTitle.setPrefWidth(300);
		
		GridPane gp =new GridPane();
		gp.add(searchByKeyTitle, 700, 100);
		gp.add(searchByKeyAuthor, 800, 100);
		gp.add(searchMovieID, 700, 200);
		gp.add(searchByTitle, 800, 200);
		
		gp.setAlignment(Pos.CENTER);
		
		bp.setCenter(gp);
		bp.setStyle("-fx-background-color: #F8EED9;");
		Button back =new Button("Back");
		back.setStyle("-fx-background-color: #FFFBD6;");
		back.setOnAction(a ->{
			primaryStage.setScene(oldScene);		
			primaryStage.setFullScreen(true);
		});
		bp.setBottom(back);
		bp.setStyle("-fx-background-color: #43A76D;");

		Scene scene =new Scene(bp,1100,700);
		primaryStage.setScene(scene);		
		primaryStage.setFullScreen(true);
		primaryStage.show();
		
		searchMovieID.setOnAction(a ->{
			Scene scenee =new Scene(new SearchMovieID(primaryStage,scene),1100,700);
		});
		searchByTitle.setOnAction(a ->{
			Scene scenee =new Scene(new SearchMovieTitle(primaryStage,scene),1100,700);

		});
		searchByKeyTitle.setOnAction(a ->{
			Scene scenee =new Scene(new SearchTitleByKeyword(primaryStage,scene),1100,700);

		});
		searchByKeyAuthor.setOnAction(a ->{
			Scene scenee =new Scene(new SearchDirectorByKeyword(primaryStage,scene),1100,700);

		});
	
	}
	
	

}