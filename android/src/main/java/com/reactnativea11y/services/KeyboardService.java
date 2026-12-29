package com.reactnativea11y.services;


import static com.facebook.react.uimanager.common.UIManagerType.FABRIC;

import android.app.Activity;
import android.util.Log;
import android.view.View;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.common.ViewUtil;

public class KeyboardService {
  private final ReactApplicationContext context;

  public KeyboardService(ReactApplicationContext context) {
    this.context = context;
  }

  public void setKeyboardFocus(int tag) {
    final Activity activity = context.getCurrentActivity();

    if (activity == null) {
      return;
    }

    activity.runOnUiThread(() -> {
      try {
        int uiManagerType = ViewUtil.getUIManagerType(tag);
        UIManager uiManager = uiManagerType == FABRIC
          ? UIManagerHelper.getUIManager(context, uiManagerType)
          : context.getNativeModule(UIManagerModule.class);
        if (uiManager == null) {
          return;
        }

        View view = uiManager.resolveView(tag);
        if (view != null) {
          view.requestFocus();
        }
      } catch (IllegalViewOperationException error) {
        Log.e("KEYBOARD_FOCUS_ERROR", error.getMessage());
      }
    });
  }

}
