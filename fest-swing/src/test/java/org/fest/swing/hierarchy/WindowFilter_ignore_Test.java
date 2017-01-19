/*
 * Created on Nov 1, 2007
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
 * Copyright @2007-2013 the original author or authors.
 */
package org.fest.swing.hierarchy;

import static org.fest.assertions.Assertions.assertThat;
import static org.fest.swing.test.builder.JButtons.button;
import static org.fest.swing.test.builder.JDialogs.dialog;

import java.awt.*;

import javax.swing.JDialog;

import org.fest.swing.annotation.RunsInEDT;
import org.fest.swing.edt.GuiTask;
import org.fest.swing.test.swing.TestDialog;
import org.fest.swing.test.swing.TestWindow;
import org.junit.Assert;
import org.junit.Test;

/**
 * Tests for {@link WindowFilter#ignore(Component)}.
 * 
 * @author Alex Ruiz
 */
public class WindowFilter_ignore_Test extends WindowFilter_TestCase {
  @Test
  public void should_ignore_Component() {
    Component c = button().createNew();
    addToImplicitlyIgnoredMap(c);
    ignore(filter, c);
    assertThat(allIgnored()).containsOnly(c);
    assertThatNoComponentsAreImplicitlyIgnored();
  }

  @Test
  public void should_ignore_owned_Windows() {
    TestWindow window = TestWindow.createNewWindow(getClass());
    TestDialog dialog = TestDialog.createNewDialog(window);
    addToImplicitlyIgnoredMap(window, dialog);
    ignore(filter, window);
    assertThat(allIgnored()).containsOnly(window, dialog);
    assertThatNoComponentsAreImplicitlyIgnored();
  }

  @Test
  public void should_ignore_children_of_shared_invisible_Frame() {
    JDialog dialog1 = dialog().createNew();
    addToImplicitlyIgnoredMap(dialog1);

    JDialog dialog2 = dialog().createNew();
    addToImplicitlyIgnoredMap(dialog2);

    try {
      Window ownerWindow = dialog1.getOwner();
      Assert.assertEquals(ownerWindow, dialog2.getOwner());

      ignore(filter, ownerWindow);
      assertThat(allIgnored()).isEmpty();

      dialog1.setVisible(true);
      dialog2.setVisible(true);

      ignore(filter, ownerWindow);
      assertThat(allIgnored()).containsOnly(dialog1, dialog2);

      dialog1.dispose();
      filter.ignored.clear();
      ignore(filter, ownerWindow);
      assertThat(allIgnored()).containsOnly(dialog2);

      dialog2.dispose();
      filter.ignored.clear();
      ignore(filter, ownerWindow);
      assertThat(allIgnored()).isEmpty();
    }
    finally {
      dialog1.dispose();
      dialog2.dispose();
    }

    assertThatNoComponentsAreImplicitlyIgnored();
  }

  @RunsInEDT
  private static void ignore(final WindowFilter filter, final Component c) {
    GuiTask.execute(() -> filter.ignore(c));
  }
}
