package com.example.flashtoggle;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

public class MainActivity extends Activity {

    private CameraManager cameraManager;
    private String cameraId;
    private boolean isOn = false;
    private Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setGravity(Gravity.CENTER);
        root.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        button = new Button(this);
        button.setTextSize(28);
        button.setAllCaps(false);
        button.setLayoutParams(new LinearLayout.LayoutParams(700, 400));
        root.addView(button);
        setContentView(root);
        updateButton();

        cameraManager = (CameraManager) getSystemService(Context.CAMERA_SERVICE);
        try {
            for (String id : cameraManager.getCameraIdList()) {
                CameraCharacteristics c = cameraManager.getCameraCharacteristics(id);
                Boolean hasFlash = c.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                Integer facing = c.get(CameraCharacteristics.LENS_FACING);
                if (hasFlash != null && hasFlash
                        && facing != null && facing == CameraCharacteristics.LENS_FACING_BACK) {
                    cameraId = id;
                    break;
                }
            }
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }

        if (cameraId == null) {
            Toast.makeText(this, "플래시를 찾을 수 없어요", Toast.LENGTH_LONG).show();
            button.setEnabled(false);
        }

        button.setOnClickListener(v -> toggle());
    }

    private void toggle() {
        try {
            isOn = !isOn;
            cameraManager.setTorchMode(cameraId, isOn);
            updateButton();
        } catch (CameraAccessException e) {
            isOn = !isOn;
            Toast.makeText(this, "플래시 제어 실패: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void updateButton() {
        button.setText(isOn ? "플래시 끄기 (ON)" : "플래시 켜기 (OFF)");
        button.setBackgroundColor(isOn ? Color.parseColor("#FFD54F") : Color.parseColor("#E0E0E0"));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (isOn && cameraId != null) {
            try { cameraManager.setTorchMode(cameraId, false); } catch (Exception ignored) {}
        }
    }
}
