package com.example.easynews.common.popup;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class PopUpViewModel extends ViewModel {
    public MutableLiveData<String> toastTrigger = new MutableLiveData<>();
    public LiveData<String> getToastTrigger(){
        return toastTrigger;
    }
    public void triggerToast(String message){
        toastTrigger.setValue(message);
    }
}
