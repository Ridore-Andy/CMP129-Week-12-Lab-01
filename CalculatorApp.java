import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;

public class CalculatorApp extends Application 
{
    String selectedOperator = "+";
    double firstNumber = 0;
    boolean clearOnNextDigit = false;

    @Override
    public void start(Stage primaryStage)
    {
        TextField numResult = new TextField();
        numResult.setEditable(false);
        numResult.setPromptText("Result");

        //Buttons for numbers 0-9
        Button b0 = new Button("0");
        Button b1 = new Button("1");
        Button b2 = new Button("2");
        Button b3 = new Button("3");
        Button b4 = new Button("4");
        Button b5 = new Button("5");
        Button b6 = new Button("6");
        Button b7 = new Button("7");
        Button b8 = new Button("8");
        Button b9 = new Button("9");

        // Number button event handlers
        Button[] numButtons = {b0,b1,b2,b3,b4,b5,b6,b7,b8,b9};
        for(int i=0; i<numButtons.length; i++)
        {
            Button bNum = numButtons[i];
            bNum.setOnAction(event ->{
                if(clearOnNextDigit)
                {
                    numResult.clear();
                    clearOnNextDigit = false;
                }
                numResult.setText(numResult.getText()+bNum.getText());
            });
        }

        // Buttons for addition, subtraction, multiplication, and division
        Button addButton = new Button("+");
        Button subButton = new Button("-");
        Button mulButton = new Button("*");
        Button divButton = new Button("/");
        Button clearButton = new Button("C");
        Button sumButton = new Button("=");

        // Operator button event handlers
        addButton.setOnAction(event -> {
            firstNumber = Double.parseDouble(numResult.getText());
            clearOnNextDigit = true;
            selectedOperator = "+";
            numResult.setText("+");
        });

        subButton.setOnAction(event -> {
            firstNumber = Double.parseDouble(numResult.getText());
            clearOnNextDigit = true;
            selectedOperator = "-";
            numResult.setText("-");
        });

        mulButton.setOnAction(event -> {
            firstNumber = Double.parseDouble(numResult.getText());
            clearOnNextDigit = true;
            selectedOperator = "*";
            numResult.setText("*");
        });

        divButton.setOnAction(event -> {
            firstNumber = Double.parseDouble(numResult.getText());
            clearOnNextDigit = true;
            selectedOperator = "/";
            numResult.setText("/");
        });

        // Clear button event handler
        clearButton.setOnAction(event -> {
            numResult.clear();
            selectedOperator = "+";
            firstNumber = 0;
            clearOnNextDigit = false;
        });

        //gridpane layout
        GridPane gp = new GridPane();
        //row 0
        gp.add(b7,0,0);
        gp.add(b8,1,0);
        gp.add(b9,2,0);
        gp.add(divButton,3,0);
        //row 1
        gp.add(b4,0,1);
        gp.add(b5,1,1);
        gp.add(b6,2,1);
        gp.add(mulButton,3,1);
        //row 2
        gp.add(b1,0,2);
        gp.add(b2,1,2);
        gp.add(b3,2,2);
        gp.add(subButton,3,2);
        //row 3
        gp.add(clearButton,0,3);
        gp.add(b0,1,3);
        gp.add(sumButton,2,3);
        gp.add(addButton,3,3);

        // Calculate button mechanics
        sumButton.setOnAction(event -> {
            try 
            {
                double secondNumber = Double.parseDouble(numResult.getText());
                double result = 0;

                if (selectedOperator.equals("+")) 
                {result = firstNumber + secondNumber;} 
                else if (selectedOperator.equals("-")) 
                {result = firstNumber - secondNumber;} 
                else if (selectedOperator.equals("*")) 
                {result = firstNumber * secondNumber;} 
                else if (selectedOperator.equals("/")) 
                {
                    if (secondNumber == 0) 
                    {
                        numResult.setText("Invalid input!");
                        return;
                    }
                    result = firstNumber / secondNumber;
                }

                numResult.setText(String.valueOf(result));
                clearOnNextDigit = true;
            } 
            
            catch (NumberFormatException e) 
            {numResult.setText("Invalid input!");}
        });

        VBox vbox = new VBox(20,numResult,gp);

        Scene scene = new Scene(vbox, 250, 250);
        primaryStage.setScene(scene);
        primaryStage.setTitle("CalculatorApp");
        primaryStage.show();
    }

    public static void main(String[] args) 
    {launch(args);}
}