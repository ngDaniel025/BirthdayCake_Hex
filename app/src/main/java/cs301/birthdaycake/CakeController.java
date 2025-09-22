package cs301.birthdaycake;

import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;


public class CakeController implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    private CakeView cakeView;
    private CakeModel cakeModel;

    public CakeController(CakeView cakeView){
        this.cakeView =  cakeView;
        this.cakeModel = cakeView.getCakeModel();

    }


    public void onClick(View view){
        Log.d("cake", "click!");
        this.cakeModel.isLit = false;
        cakeView.invalidate();

    }


    @Override
    public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
        this.cakeModel.hasCandles = false;
        cakeView.invalidate();
    }
}
