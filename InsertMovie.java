package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class InsertMovie extends Pane {

	public InsertMovie(Stage primaryStage,Scene oldScene) {

		Button readFile =new Button("Read from file");
		readFile.setStyle("-fx-background-color: #FFFBD6;");

		readFile.setOnAction(a ->{
			FileChooser file =new FileChooser();	
			File c = file.showOpenDialog(primaryStage);
			if (c != null) {
				int countLines=0;
				try (Scanner scan = new Scanner(c)) {
					while (scan.hasNextLine()) {
						String [] str = scan.nextLine().split(",");
						if(str.length==6) {
						MovieRecords movie =new MovieRecords(Integer.parseInt(str[0].trim()),str[1].trim(),str[2].trim(),str[3].trim(),Integer.parseInt(str[4].trim())
								,Integer.parseInt(str[5].trim()));
						MovieRecords.movieList.add(movie);
						countLines++;
						}else {
						     Alert alert = new Alert(AlertType.ERROR);
			                    alert.setTitle("ERROR!");
			                    alert.setContentText("Invalid line format: " +countLines );
			                    alert.showAndWait();
						}
					}Alert alert = new Alert(AlertType.INFORMATION);
						alert.setTitle("SUCCESS!");
						alert.setContentText("The movie added successfully");
						alert.showAndWait();
				} catch (FileNotFoundException e) {
					e.printStackTrace();
				} catch (NumberFormatException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}
		});

		GridPane gp =new GridPane();
		gp.setPadding(new Insets(200,50,50,50));
		TextField idTf =new TextField();
		TextField titleTf =new TextField();
		TextField directorTf =new TextField();
		TextField genreTf =new TextField();
		TextField releaseTf =new TextField();
		TextField ratingTf =new TextField();
		
		Label bookIdLabel = new Label("MovieID");
		bookIdLabel.setFont(new Font(20));
		Label titleLabel = new Label("Title");
		titleLabel.setFont(new Font(20));
		Label directorLabel = new Label("Director");
		directorLabel.setFont(new Font(20));
		Label genreLabel = new Label("Genre");
		genreLabel.setFont(new Font(20));
		Label releaseLabel = new Label("Release Year");
		releaseLabel.setFont(new Font(20));
		Label ratingLabel = new Label("Rating");
		ratingLabel.setFont(new Font(20));
		
		
		gp.add(bookIdLabel, 0, 0);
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
		
		VBox vb1 =new VBox(20);
		vb1.getChildren().addAll(gp,readFile);
		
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
		
		Button add = new Button("Add");
		add.setStyle("-fx-background-color: #FFFBD6;");

		add.setOnAction(a ->{
			if(idTf.getText()==null||directorTf.getText()==null||titleTf.getText()==null||genreTf.getText()==null||releaseTf.getText()==null||ratingTf.getText()==null) {
			    Alert alert = new Alert(AlertType.ERROR);
			    alert.setTitle("Error");
			    alert.setContentText("Please add all the information");
			    alert.showAndWait();

			}
			else {
				if(Integer.parseInt(ratingTf.getText())>5||Integer.parseInt(ratingTf.getText())<1||Integer.parseInt(releaseTf.getText())<=0) {
					  Alert alert = new Alert(AlertType.ERROR);
					    alert.setTitle("Error");
					    alert.setContentText("Please rating should be between 1 and 5 OR year shoul be more than 0");
					    alert.showAndWait();
				}
				else {
				MovieRecords movieObj =new MovieRecords(Integer.parseInt(idTf.getText()),titleTf.getText(),directorTf.getText(),genreTf.getText(),
						Integer.parseInt(releaseTf.getText()),Integer.parseInt(ratingTf.getText()));
				MovieRecords.movieList.add(movieObj);
				Alert alert = new Alert(AlertType.INFORMATION);
				alert.setTitle("SUCCESS!");
				alert.setContentText("The book added successfully");
				alert.showAndWait();

				
				}
				idTf.clear();
				directorTf.clear();
				titleTf.clear();
				genreTf.clear();
				releaseTf.clear();
				ratingTf.clear();
			}
		});
		
		HBox hb1 =new HBox(30);
		Button tv =new Button("Table View");
		tv.setStyle("-fx-background-color: #FFFBD6;");
		Button edit = new Button ("Update");
		edit.setStyle("-fx-background-color: #FFFBD6;");
		hb1.getChildren().addAll(back,add,tv,edit);
		
	
		
		vb.getChildren().addAll(img,hb1);

		HBox hb =new HBox(300);
		hb.setPadding(new Insets(50,50,50,50));
		hb.getChildren().addAll(vb,vb1);
		hb.setStyle("-fx-background-color: #43A76D;");

		Scene scene =new Scene(hb,1100,700);
		primaryStage.setScene(scene);		
		primaryStage.setFullScreen(true);
		primaryStage.show();
		
		edit.setOnAction(a ->{
			Scene scenee =new Scene(new UpdateMovie(primaryStage,scene),1100,700);
			
		});
		tv.setOnAction(a ->{
			Scene scenee =new Scene(new MovieTableView(primaryStage,scene),1100,700);

		});
	}
//		 Alert alert = new Alert(AlertType.ERROR);
//	    alert.setTitle("Error");
//	    alert.setHeaderText(null);
//	    alert.setContentText("Please add a photo for the employee.");
//	    alert.showAndWait();
//	

}