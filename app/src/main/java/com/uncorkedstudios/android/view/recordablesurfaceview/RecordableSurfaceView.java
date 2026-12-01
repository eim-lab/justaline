// Copyright 2018 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//      http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.uncorkedstudios.android.view.recordablesurfaceview;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import java.io.File;
import java.io.IOException;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class RecordableSurfaceView extends GLSurfaceView {

    public interface RendererCallbacks {
        void onSurfaceCreated();
        void onSurfaceChanged(int width, int height);
        void onSurfaceDestroyed();
        void onContextCreated();
        void onPreDrawFrame();
        void onDrawFrame();
    }

    private RendererCallbacks mCallbacks;
    private boolean mIsRecording = false;

    public RecordableSurfaceView(Context context) {
        super(context);
        init();
    }

    public RecordableSurfaceView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        setEGLContextClientVersion(2);
    }

    public void setRendererCallbacks(RendererCallbacks callbacks) {
        mCallbacks = callbacks;
        setRenderer(new Renderer() {
            @Override
            public void onSurfaceCreated(GL10 gl, EGLConfig config) {
                if (mCallbacks != null) {
                    mCallbacks.onSurfaceCreated();
                    mCallbacks.onContextCreated();
                }
            }

            @Override
            public void onSurfaceChanged(GL10 gl, int width, int height) {
                if (mCallbacks != null) {
                    mCallbacks.onSurfaceChanged(width, height);
                }
            }

            @Override
            public void onDrawFrame(GL10 gl) {
                if (mCallbacks != null) {
                    mCallbacks.onPreDrawFrame();
                    mCallbacks.onDrawFrame();
                }
            }
        });
    }

    public void resume() {
        super.onResume();
    }

    public void pause() {
        super.onPause();
    }

    public void initRecorder(File outputFile, int width, int height, Integer videoBitrate, Integer audioBitrate) throws IOException {
    }

    public boolean startRecording() {
        mIsRecording = true;
        return true;
    }

    public boolean stopRecording() {
        mIsRecording = false;
        return true;
    }
}
