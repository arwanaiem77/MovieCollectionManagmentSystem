package application;

import java.util.ArrayList;
import java.util.Collections;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class MaxDirectorSccene extends Pane {
	ArrayList<String> directorList=new ArrayList<>();
	ArrayList<String> maxDirectorList=new ArrayList<>();
	ArrayList<String> movieList=new ArrayList<>();


	public MaxDirectorSccene(Stage primaryStage,Scene oldScene) {
		BorderPane bp =new BorderPane();
		VBox vb =new VBox(10);
		vb.setAlignment(Pos.CENTER);
		for (int i=0;i<MovieRecords.movieList.size();i++) {
			directorList.add(MovieRecords.movieList.get(i).getDirector());
		}

		Collections.sort(directorList);
		
		int count=1;
		int maxCount=1;
		String str =directorList.get(0);
		String strMax;

		for (int i=1;i<directorList.size();i++) {
			if (directorList.get(i).equals(str))
				count++;
			else {
				if(count>maxCount) {
					maxCount=count;
					strMax=str;
					maxDirectorList.clear();
					maxDirectorList.add(str);
				}else if(count == maxCount) {
					maxDirectorList.add(str);
				}
				count=1;
				str=directorList.get(i);
			}
		}
		if(count>maxCount) {
			maxCount=count;
			maxDirectorList.clear();
			maxDirectorList.add(str);
		}else if(count == maxCount) {
			maxDirectorList.add(str);
		}
		
	     for (String author : maxDirectorList) {
	            Label l1 = new Label("Director with Maximum movies: " + author + " : " + maxCount + " movies");
	            l1.setFont(new Font(20));
	            vb.getChildren().add(l1);

	            for (int i = 0; i < MovieRecords.movieList.size(); i++) {
	                if (MovieRecords.movieList.get(i).getDirector().equals(author)) {
	                    String bookTitle = MovieRecords.movieList.get(i).getTitle();
	                    Label bookLabel = new Label(bookTitle);
	                    bookLabel.setFont(new Font(15));
	                    vb.getChildren().add(bookLabel);
	                }
	            }
	     }
		

		
       bp.setCenter(vb);
		
		
       for (String movieTitle : movieList) {
           Label movieLabel = new Label(movieTitle);
           movieLabel.setFont(new Font(15));
           vb.getChildren().add(movieLabel);
       }
		bp.setStyle("-fx-background-color: #43A76D;");
    	Button back =new Button("Back");
		back.setStyle("-fx-background-color: #FFFBD6;");
		back.setOnAction(a ->{
			primaryStage.setScene(oldScene);		
			primaryStage.setFullScreen(true);
		});
		bp.setBottom(back);
		Scene scene =new Scene(bp,1100,700);
		primaryStage.setScene(scene);		
		primaryStage.setFullScreen(true);
		primaryStage.show();
	}
}