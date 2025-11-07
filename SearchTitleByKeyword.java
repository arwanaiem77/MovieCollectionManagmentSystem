package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class SearchTitleByKeyword extends Pane{

	public SearchTitleByKeyword(Stage primaryStage,Scene oldScene) {
			Button back =new Button("Back");
			back.setStyle("-fx-background-color: #FFFBD6;");
			back.setOnAction(a ->{
				primaryStage.setScene(oldScene);		
				primaryStage.setFullScreen(true);
			});
			
			BorderPane bp =new BorderPane();
			Label l =new Label(" Title : ");
			l.setFont(new Font(20));
			TextField tf =new TextField();
			Button search =new Button("search");
			search.setStyle("-fx-background-color: #FFFBD6;");

			HBox hb =new HBox(10);
			hb.getChildren().addAll(l,tf,search,back);
			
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
			
			search.setOnAction(a ->{			
				tv.getItems().clear();

				String keyword=tf.getText().toLowerCase();
				ObservableList<MovieRecords> ov1 = FXCollections.observableArrayList();

				for(int i=0; i<MovieRecords.movieList.size();i++) {
					if(MovieRecords.movieList.get(i).getTitle().toLowerCase().contains(keyword))
						ov1.add(MovieRecords.movieList.get(i));
					
				}
				tv.setItems(ov1);
			
				
			});
			bp.setStyle("-fx-background-color: #F8EED9;");
			Scene scene =new Scene(bp,1100,700);
			primaryStage.setScene(scene);		
			primaryStage.setFullScreen(true);
			primaryStage.show();
			
	}
	
	

}