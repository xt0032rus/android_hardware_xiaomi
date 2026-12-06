package org.lineageos.dspvolume.xiaomi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.util.Log;

import android.os.Bundle;

public class VolumeListenerReceiver extends BroadcastReceiver {

    // Dolby expects the stock 0-150 music volume range, while the UI can use
    // fewer steps (25 on fuxi). Keep the UI steps and scale before sending.
    static int scaleVolume(AudioManager audioManager, int current) {
        int max = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC);
        if (max <= 0) {
            return current;
        }
        return Math.round(current * 150f / max);
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        if (context == null) {
            return;
        }

        if(intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", 0) == AudioManager.STREAM_MUSIC) {
            AudioManager audioManager = context.getSystemService(AudioManager.class);
            int current = intent.getIntExtra(
                            "android.media.EXTRA_VOLUME_STREAM_VALUE",
                            0
                          );
            int scaled = scaleVolume(audioManager, current);
            audioManager.setParameters("volume_change=" + scaled + ";flags=8");
        }
    }
}
