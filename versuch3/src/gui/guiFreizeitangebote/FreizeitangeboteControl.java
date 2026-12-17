package gui.guiFreizeitangebote;
import business.SportvereinModel;
import javafx.stage.Stage;
import ownUtil.ObserverVonAdnine;

public class FreizeitangeboteControl implements ObserverVonAdnine{	
	private FreizeitangeboteView
 		freizeitangeboteView;
	private SportvereinModel sportvereineModel;
	public FreizeitangeboteControl(Stage primaryStage){
 		this.sportvereineModel = SportvereinModel.getInstance(); 		
		this.freizeitangeboteView 
		 	= new FreizeitangeboteView(this, primaryStage,
			sportvereineModel);
		this.sportvereineModel.addObserverVonAdnine(this);
	}
	
	@Override
    public void update() {
   	 this.freizeitangeboteView.zeigeSportvereineAn();
    }
}
