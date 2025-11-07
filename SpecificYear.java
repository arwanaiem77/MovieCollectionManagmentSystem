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

public class SpecificYear extends Pane {

	ArrayList<Integer> specificYearList=new ArrayList<>();

	public SpecificYear(Stage primaryStage,Scene oldScene) {
		BorderPane bp =new BorderPane();
		VBox vb =new VBox(10);
		vb.setAlignment(Pos.CENTER);
		for (int i=0;i<MovieRecords.movieList.size();i++) {
			specificYearList.add(MovieRecords.movieList.get(i).getReleaseYear());
		}

		Collections.sort(specificYearList);
		
		int count=1;			
		int j =specificYearList.get(0);

		for (int i=1;i<specificYearList.size();i++) {
			if (specificYearList.get(i).equals(j))
				count++;
			else {
				Label l=new Label(j+":"+count);
				l.setFont(new Font(20));
				vb.getChildren().add(l);
				count=1;
				j=specificYearList.get(i);
			}
		}
		Label l=new Label(j+":"+count);
		l.setFont(new Font(20));
		vb.getChildren().add(l);
		
       bp.setCenter(vb);
		
		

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