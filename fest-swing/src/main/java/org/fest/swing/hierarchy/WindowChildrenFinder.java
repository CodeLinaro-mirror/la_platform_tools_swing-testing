/*
 * Created on Oct 22, 2007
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

import static org.fest.util.Arrays.isNullOrEmpty;
import static org.fest.util.Lists.emptyList;
import static org.fest.util.Lists.newArrayList;

import java.awt.Component;
import java.awt.Container;
import java.awt.Window;
import java.util.Collection;

import org.jetbrains.annotations.NotNull;

import org.fest.swing.annotation.RunsInCurrentThread;

/**
 * Find children {@code Component}s in a {@code Window}.
 *
 * @author Yvonne Wang
 */
final class WindowChildrenFinder implements ChildrenFinderStrategy {
  @RunsInCurrentThread
  @Override
  public @NotNull Collection<Component> nonExplicitChildrenOf(@NotNull Container c) {
    if (!(c instanceof Window)) {
      return emptyList();
    }
    return ownedWindows((Window)c);
  }

  @RunsInCurrentThread
  private @NotNull Collection<Component> ownedWindows(@NotNull Window w) {
    Component[] windows = w.getOwnedWindows();
    if (isNullOrEmpty(windows)) {
      return emptyList();
    }
    Collection<Component> windowsList = newArrayList();
    for (Component c : windows) {
      if (c.isDisplayable()) {
        windowsList.add(c);
      }
    }
    return windowsList;
  }
}
