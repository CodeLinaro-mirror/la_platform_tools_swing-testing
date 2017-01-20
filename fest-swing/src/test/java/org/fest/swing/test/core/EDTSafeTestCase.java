/*
 * Created on Jul 24, 2009
 * 
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with
 * the License. You may obtain a copy of the License at
 * 
 * http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on
 * an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations under the License.
 * 
 * Copyright @2009-2013 the original author or authors.
 */
package org.fest.swing.test.core;

import org.fest.swing.edt.FailOnThreadViolationRepaintManager;
import org.junit.After;
import org.junit.BeforeClass;
import org.junit.Rule;
import org.junit.rules.Timeout;

import java.awt.*;

/**
 * Base test case that ensures that Swing components are created and accessed in the EDT.
 * 
 * @author Alex Ruiz
 */
public abstract class EDTSafeTestCase {
  @Rule
  public Timeout globalTimeout = Timeout.seconds(60);

  @BeforeClass
  public static void setUpOnce() {
    FailOnThreadViolationRepaintManager.install();
  }

  @After
  public void checkOpenFrames() {
    boolean frameFound = false;
    for (Frame frame : Frame.getFrames()) {
      if (frame.isDisplayable()) {
        frameFound = true;
        frame.dispose();
      }
    }

    if (frameFound) {
      throw new RuntimeException(String.format("Test in %s finished with open frames", getClass().getSimpleName()));
    }
  }
}
