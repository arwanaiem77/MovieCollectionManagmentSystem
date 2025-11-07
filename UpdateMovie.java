package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class UpdateMovie extends Pane{

	public UpdateMovie(Stage primaryStage,Scene oldScene) {
	
		
		GridPane gp =new GridPane();
		gp.setPadding(new Insets(200,50,50,50));
		TextField idTf =new TextField();
		TextField titleTf =new TextField();
		TextField directorTf =new TextField();
		TextField genreTf =new TextField();
		TextField releaseTf =new TextField();
		TextField ratingTf =new TextField();
		Label movieIdLabel = new Label("movieID");
		movieIdLabel.setFont(new Font(20));
		Label titleLabel = new Label("Title");
		titleLabel.setFont(new Font(20));
		Label directorLabel = new Label("Author");
		directorLabel.setFont(new Font(20));
		Label genreLabel = new Label("Category");
		genreLabel.setFont(new Font(20));
		Label releaseLabel = new Label("Published Year");
		releaseLabel.setFont(new Font(20));
		Label ratingLabel = new Label("ISBN");
		ratingLabel.setFont(new Font(20));
		
		
		gp.add(movieIdLabel, 0, 0);
		gp.add(idTf, 1, 0);
		gp.add(titleLabel, 0, 1);
		gp.add(titleTf, 1, 1);
		gp.add(directorLabel, 0, 2);
		gp.add(directorTf, 1, 2);
		gp.add(genreLabel, 0, 3);
		gp.add(genreTf, 1, 3);	
		gp.add(releaseLabel, 0, 4);
		gp.add(releaseTf, 1, 4);
		gp.add(ratingLabel, 0, 5);
		gp.add(ratingTf, 1, 5);
		
		HBox hbox =new HBox(7);
		TextField tf =new TextField();
		Button edit =new Button("Edit");
		Label l=new Label("Enter Thie BookID:");
		l.setFont(new Font(20));
		hbox.getChildren().addAll(l,tf,edit);
		edit.setStyle("-fx-background-color: #FFFBD6;");

		edit.setOnAction(a ->{
			for (int i=0;i<MovieRecords.movieList.size()-1;i++) {
				if(Integer.parseInt(tf.getText())== MovieRecords.movieList.get(i).getMovieId()) {
					idTf.setText(String.valueOf(MovieRecords.movieList.get(i).getMovieId()));
					directorTf.setText(MovieRecords.movieList.get(i).getDirector());
					titleTf.setText(MovieRecords.movieList.get(i).getTitle());
					genreTf.setText(MovieRecords.movieList.get(i).getGenre());
					releaseTf.setText(String.valueOf(MovieRecords.movieList.get(i).getReleaseYear()));
					ratingTf.setText(String.valueOf(MovieRecords.movieList.get(i).getRating()));
					
				}
			}
		});
		
		VBox vb1 =new VBox(200);
		vb1.getChildren().addAll(gp,hbox);
		
		VBox vb =new VBox(100);
		ImageView img =new ImageView (new Image("mm.png"));
		img.setFitWidth(600);
		img.setFitHeight(600);
		
		Button back =new Button("Back");
		back.setStyle("-fx-background-color: #FFFBD6;");
		back.setOnAction(a ->{
			primaryStage.setScene(oldScene);		
			primaryStage.setFullScreen(true);
		});
		
		Button saveEditing = new Button("Save Edit");
		saveEditing.setStyle("-fx-background-color: #FFFBD6;");

		saveEditing.setOnAction(a ->{
			MovieRecords movie=null ;
			 for (int i=0;i<MovieRecords.movieList.size();i++) {
		            if (MovieRecords.movieList.get(i).getMovieId() == Integer.parseInt(idTf.getText())) {
		            	movie = MovieRecords.movieList.get(i);
		                break;
		            }
		        }
			 movie.setMovieId(Integer.parseInt(idTf.getText()));
			 movie.setTitle(titleTf.getText());
			 movie.setDirector(directorTf.getText());
			 movie.setGenre(genreTf.getText());
			 movie.setReleaseYear(Integer.parseInt(releaseTf.getText()));
			 movie.setRating(Integer.parseInt(ratingTf.getText()));			
			//BookRecords.bookList.set(Integer.parseInt(idTf.getText()), book);

				Alert alert = new Alert(AlertType.INFORMATION);
				alert.setTitle("SUCCESS!");
				alert.setContentText("The information edited successfully");
				alert.showAndWait();

				idTf.clear();
				directorTf.clear();
				titleTf.clear();
				genreTf.clear();
				releaseTf.clear();
				ratingTf.clear();	
			
		});
		
		HBox hb1 =new HBox(20);
		hb1.getChildren().addAll(back,saveEditing);
		
		vb.getChildren().addAll(img,hb1);

		HBox hb =new HBox(300);
		hb.setPadding(new Insets(50,50,50,50));
		hb.getChildren().addAll(vb,vb1);
		hb.setStyle("-fx-background-color: #43A76D;");
		
		Scene scene =new Scene(hb,1100,700);
		primaryStage.setScene(scene);		
		primaryStage.setFullScreen(true);
		primaryStage.show();




	}


}
