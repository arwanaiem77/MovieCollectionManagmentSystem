package application;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MovieTableView extends Pane {
	public MovieTableView(Stage primaryStage,Scene oldScene) {
		Button back =new Button("Back");
		back.setStyle("-fx-background-color: #FFFBD6;");
		back.setOnAction(a ->{
			primaryStage.setScene(oldScene);		
			primaryStage.setFullScreen(true);
		});

		BorderPane bp =new BorderPane();
		ComboBox<String> Sorting =new ComboBox<>();

		HBox hb =new HBox(10);
		hb.getChildren().addAll(Sorting,back);

		TableView<MovieRecords> tv = new TableView<MovieRecords>();
		ObservableList<MovieRecords> ov = FXCollections.observableArrayList();
		for (int i = 0; i < MovieRecords.movieList.size(); i++) {
		    ov.add(MovieRecords.movieList.get(i));
		}
		TableColumn<MovieRecords,Integer> tc1 =new TableColumn<>("MovieID");
		tc1.setCellValueFactory(new PropertyValueFactory<>("movieId"));
		TableColumn<MovieRecords,String> tc2 =new TableColumn<>("Title");
		tc2.setCellValueFactory(new PropertyValueFactory<>("title"));
		TableColumn<MovieRecords,String> tc3 =new TableColumn<>("Director");
		tc3.setCellValueFactory(new PropertyValueFactory<>("director"));
		TableColumn<MovieRecords,String> tc4 =new TableColumn<>("Genre");
		tc4.setCellValueFactory(new PropertyValueFactory<>("genre"));
		TableColumn<MovieRecords,Integer> tc5 =new TableColumn<>("Release Year");
		tc5.setCellValueFactory(new PropertyValueFactory<>("releaseYear"));
		TableColumn<MovieRecords,String> tc6 =new TableColumn<>("Rating");
		tc6.setCellValueFactory(new PropertyValueFactory<>("rating"));

		tv.getColumns().addAll(tc1, tc2, tc3, tc4, tc5,tc6);
		tv.setItems(ov);

		bp.setCenter(tv);
		bp.setTop(hb);


		Sorting.getItems().addAll("Title", "Director", "Release Year");
		Sorting.setOnAction(a -> {
		    String selected = Sorting.getSelectionModel().getSelectedItem();
		    ArrayList<MovieRecords> temp = new ArrayList<>();
		    for (int i = 0; i < MovieRecords.movieList.size(); i++) {
		        temp.add(MovieRecords.movieList.get(i));
		    }

		    if (selected.equals("Title")) {	
		        Collections.sort(temp, Comparator.comparing(MovieRecords::getTitle));
		    } else if (selected.equals("Director")) {	
		        Collections.sort(temp, Comparator.comparing(MovieRecords::getDirector));
		    } else if (selected.equals("Release Year")) {			    
		        Collections.sort(temp, Comparator.comparingInt(MovieRecords::getReleaseYear));
		    }
		    
		    MovieRecords.movieList.clear();
		    for(int i=0;i<temp.size();i++) {
		    	MovieRecords.movieList.add(temp.get(i));
		    }

		    ObservableList<MovieRecords> ov1 = FXCollections.observableArrayList();
		    for (int i = 0; i < MovieRecords.movieList.size(); i++) {
		        ov1.add(MovieRecords.movieList.get(i));
		    }
		    tv.setItems(ov1);
		});




		Scene scene =new Scene(bp,1100,700);
		primaryStage.setScene(scene);		
		primaryStage.setFullScreen(true);
		primaryStage.show();
	}

}