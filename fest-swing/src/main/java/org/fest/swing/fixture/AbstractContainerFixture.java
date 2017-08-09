/*
 * Created on Apr 10, 2007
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
package org.fest.swing.fixture;

import static org.fest.swing.core.ComponentLookupScope.SHOWING_ONLY;
import static org.fest.swing.timing.Pause.pause;
import static org.fest.swing.timing.Timeout.timeout;
import static org.fest.util.Preconditions.checkNotNull;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dialog;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JToggleButton;
import javax.swing.JToolBar;
import javax.swing.JTree;
import javax.swing.text.JTextComponent;

import org.fest.swing.annotation.RunsInEDT;
import org.fest.swing.core.ComponentFinder;
import org.fest.swing.core.ComponentFoundCondition;
import org.fest.swing.core.ComponentMatcher;
import org.fest.swing.core.GenericTypeMatcher;
import org.fest.swing.core.NameMatcher;
import org.fest.swing.core.Robot;
import org.fest.swing.core.TypeMatcher;
import org.fest.swing.driver.ComponentDriver;
import org.fest.swing.exception.ComponentLookupException;
import org.fest.swing.timing.Timeout;

/**
 * Looks up AWT or Swing {@code Component}s contained in a {@code Container}.
 *
 * @param <S> used to simulate "self types." For more information please read &quot;<a href="http://goo.gl/fjgOM"
 *          target="_blank">Emulating 'self types' using Java Generics to simplify fluent API implementation</a>.&quot;
 * @param <C> the type of {@code Container} that this fixture can manage.
 * @param <D> the type of {@link ComponentDriver} that this fixture uses internally.
 *
 * @author Alex Ruiz
 * @author Yvonne Wang
 */
public abstract class AbstractContainerFixture<S, C extends Container, D extends ComponentDriver> extends
    AbstractComponentFixture<S, C, D> implements ComponentContainerFixture, ContainerFixture<C> {
  private static final Timeout DEFAULT_DIALOG_LOOKUP_TIMEOUT = timeout(100);

  private final JMenuItemFinder menuItemFinder;

  /**
   * Creates a new {@link AbstractContainerFixture}.
   *
   * @param selfType the "self type."
   * @param robot performs simulation of user events on a {@code Container}.
   * @param type the type of the {@code Container} to find using the given {@code Robot}.
   * @throws NullPointerException if {@code robot} is {@code null}.
   * @throws NullPointerException if {@code type} is {@code null}.
   * @throws ComponentLookupException if a matching component could not be found.
   * @throws ComponentLookupException if more than one matching component is found.
   * @see org.fest.swing.core.ComponentFinder#findByType(Class)
   */
  public AbstractContainerFixture(@NotNull Class<S> selfType, @NotNull Robot robot, @NotNull Class<? extends C> type) {
    super(selfType, robot, type);
    menuItemFinder = new JMenuItemFinder(robot, target());
  }

  /**
   * Creates a new {@link AbstractContainerFixture}.
   *
   * @param selfType the "self type."
   * @param robot performs simulation of user events on a {@code Container}.
   * @param name the name of the {@code Container} to find using the given {@code Robot}.
   * @param type the type of the {@code Container} to find using the given {@code Robot}.
   * @throws NullPointerException if {@code robot} is {@code null}.
   * @throws NullPointerException if {@code type} is {@code null}.
   * @throws ComponentLookupException if a matching component could not be found.
   * @throws ComponentLookupException if more than one matching component is found.
   * @see org.fest.swing.core.ComponentFinder#findByName(String, Class)
   */
  public AbstractContainerFixture(@NotNull Class<S> selfType, @NotNull Robot robot, @Nullable String name,
      @NotNull Class<? extends C> type) {
    super(selfType, robot, name, type);
    menuItemFinder = new JMenuItemFinder(robot, target());
  }

  /**
   * Creates a new {@link AbstractContainerFixture}.
   *
   * @param selfType the "self type."
   * @param robot performs simulation of user events on the given {@code Container}.
   * @param target the {@code Container} to be.
   * @throws NullPointerException if {@code robot} is {@code null}.
   * @throws NullPointerException if {@code target} is {@code null}.
   */
  public AbstractContainerFixture(@NotNull Class<S> selfType, @NotNull Robot robot, @NotNull C target) {
    super(selfType, robot, target);
    menuItemFinder = new JMenuItemFinder(robot, target());
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JButtonFixture button() {
    return new JButtonFixture(robot(), findByType(JButton.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JButtonFixture button(@NotNull GenericTypeMatcher<? extends JButton> matcher) {
    return new JButtonFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JButtonFixture button(@Nullable String name) {
    return new JButtonFixture(robot(), findByName(name, JButton.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JCheckBoxFixture checkBox() {
    return new JCheckBoxFixture(robot(), findByType(JCheckBox.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JCheckBoxFixture checkBox(@NotNull GenericTypeMatcher<? extends JCheckBox> matcher) {
    return new JCheckBoxFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JCheckBoxFixture checkBox(@Nullable String name) {
    return new JCheckBoxFixture(robot(), findByName(name, JCheckBox.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JComboBoxFixture comboBox() {
    return new JComboBoxFixture(robot(), findByType(JComboBox.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JComboBoxFixture comboBox(@NotNull GenericTypeMatcher<? extends JComboBox> matcher) {
    return new JComboBoxFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JComboBoxFixture comboBox(@Nullable String name) {
    return new JComboBoxFixture(robot(), findByName(name, JComboBox.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull DialogFixture dialog() {
    return dialog(defaultDialogLookupTimeout());
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull DialogFixture dialog(@NotNull Timeout timeout) {
    TypeMatcher matcher = new TypeMatcher(Dialog.class, requireShowing());
    return findDialog(matcher, timeout);
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull DialogFixture dialog(@NotNull GenericTypeMatcher<? extends Dialog> matcher) {
    return dialog(matcher, defaultDialogLookupTimeout());
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull DialogFixture dialog(@NotNull GenericTypeMatcher<? extends Dialog> matcher,
      @NotNull Timeout timeout) {
    return findDialog(matcher, timeout);
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull DialogFixture dialog(@Nullable String name) {
    return dialog(name, defaultDialogLookupTimeout());
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull DialogFixture dialog(@Nullable String name, @NotNull Timeout timeout) {
    NameMatcher matcher = new NameMatcher(name, Dialog.class, requireShowing());
    return findDialog(matcher, timeout);
  }

  private @NotNull DialogFixture findDialog(@NotNull ComponentMatcher matcher, @NotNull Timeout timeout) {
    String description = "dialog to be found using matcher " + matcher;
    ComponentFoundCondition condition = new ComponentFoundCondition(description, robot().finder(), matcher);
    pause(condition, timeout);
    Dialog dialog = (Dialog) condition.found();
    return new DialogFixture(robot(), checkNotNull(dialog));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JFileChooserFixture fileChooser() {
    return fileChooser(defaultDialogLookupTimeout());
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JFileChooserFixture fileChooser(@NotNull Timeout timeout) {
    TypeMatcher matcher = new TypeMatcher(JFileChooser.class, requireShowing());
    return findFileChooser(matcher, timeout);
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JFileChooserFixture fileChooser(@NotNull GenericTypeMatcher<? extends JFileChooser> matcher) {
    return fileChooser(matcher, defaultDialogLookupTimeout());
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JFileChooserFixture fileChooser(@NotNull GenericTypeMatcher<? extends JFileChooser> matcher,
      @NotNull Timeout timeout) {
    return findFileChooser(matcher, timeout);
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JFileChooserFixture fileChooser(@Nullable String name) {
    return new JFileChooserFixture(robot(), findByName(name, JFileChooser.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JFileChooserFixture fileChooser(@Nullable String name, @NotNull Timeout timeout) {
    NameMatcher matcher = new NameMatcher(name, JFileChooser.class, requireShowing());
    return findFileChooser(matcher, timeout);
  }

  private @NotNull JFileChooserFixture findFileChooser(@NotNull ComponentMatcher matcher, @NotNull Timeout timeout) {
    String description = "file chooser to be found using matcher " + matcher;
    ComponentFoundCondition condition = new ComponentFoundCondition(description, robot().finder(), matcher);
    pause(condition, timeout);
    JFileChooser fileChooser = (JFileChooser) condition.found();
    return new JFileChooserFixture(robot(), checkNotNull(fileChooser));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JLabelFixture label() {
    return new JLabelFixture(robot(), findByType(JLabel.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JLabelFixture label(@NotNull GenericTypeMatcher<? extends JLabel> matcher) {
    return new JLabelFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JLabelFixture label(@Nullable String name) {
    return new JLabelFixture(robot(), findByName(name, JLabel.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JListFixture list() {
    return new JListFixture(robot(), findByType(JList.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JListFixture list(@NotNull GenericTypeMatcher<? extends JList> matcher) {
    return new JListFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JListFixture list(@Nullable String name) {
    return new JListFixture(robot(), findByName(name, JList.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JMenuItemFixture menuItemWithPath(@NotNull String... path) {
    return new JMenuItemFixture(robot(), menuItemFinder.menuItemWithPath(path));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JMenuItemFixture menuItem(@Nullable String name) {
    boolean requireShowing = SHOWING_ONLY.equals(robot().settings().componentLookupScope());
    return new JMenuItemFixture(robot(), finder().findByName(target(), name, JMenuItem.class, requireShowing));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JMenuItemFixture menuItem(@NotNull GenericTypeMatcher<? extends JMenuItem> matcher) {
    return new JMenuItemFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JOptionPaneFixture optionPane() {
    return optionPane(defaultDialogLookupTimeout());
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JOptionPaneFixture optionPane(@NotNull Timeout timeout) {
    TypeMatcher matcher = new TypeMatcher(JOptionPane.class, requireShowing());
    String description = "option pane to be found using matcher " + matcher;
    ComponentFoundCondition condition = new ComponentFoundCondition(description, robot().finder(), matcher);
    pause(condition, timeout);
    JOptionPane optionPane = (JOptionPane) condition.found();
    return new JOptionPaneFixture(robot(), checkNotNull(optionPane));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JPanelFixture panel() {
    return new JPanelFixture(robot(), findByType(JPanel.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JPanelFixture panel(@NotNull GenericTypeMatcher<? extends JPanel> matcher) {
    return new JPanelFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JPanelFixture panel(@Nullable String name) {
    return new JPanelFixture(robot(), findByName(name, JPanel.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JProgressBarFixture progressBar() {
    return new JProgressBarFixture(robot(), findByType(JProgressBar.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JProgressBarFixture progressBar(@NotNull GenericTypeMatcher<? extends JProgressBar> matcher) {
    return new JProgressBarFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JProgressBarFixture progressBar(@Nullable String name) {
    return new JProgressBarFixture(robot(), findByName(name, JProgressBar.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JRadioButtonFixture radioButton() {
    return new JRadioButtonFixture(robot(), findByType(JRadioButton.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JRadioButtonFixture radioButton(@NotNull GenericTypeMatcher<? extends JRadioButton> matcher) {
    return new JRadioButtonFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JRadioButtonFixture radioButton(@Nullable String name) {
    return new JRadioButtonFixture(robot(), findByName(name, JRadioButton.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JScrollBarFixture scrollBar() {
    return new JScrollBarFixture(robot(), findByType(JScrollBar.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JScrollBarFixture scrollBar(@NotNull GenericTypeMatcher<? extends JScrollBar> matcher) {
    return new JScrollBarFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JScrollBarFixture scrollBar(@Nullable String name) {
    return new JScrollBarFixture(robot(), findByName(name, JScrollBar.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JScrollPaneFixture scrollPane() {
    return new JScrollPaneFixture(robot(), findByType(JScrollPane.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JScrollPaneFixture scrollPane(@NotNull GenericTypeMatcher<? extends JScrollPane> matcher) {
    return new JScrollPaneFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JScrollPaneFixture scrollPane(@Nullable String name) {
    return new JScrollPaneFixture(robot(), findByName(name, JScrollPane.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JSliderFixture slider() {
    return new JSliderFixture(robot(), findByType(JSlider.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JSliderFixture slider(@NotNull GenericTypeMatcher<? extends JSlider> matcher) {
    return new JSliderFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JSliderFixture slider(@Nullable String name) {
    return new JSliderFixture(robot(), findByName(name, JSlider.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JSpinnerFixture spinner() {
    return new JSpinnerFixture(robot(), findByType(JSpinner.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JSpinnerFixture spinner(@NotNull GenericTypeMatcher<? extends JSpinner> matcher) {
    return new JSpinnerFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JSpinnerFixture spinner(@Nullable String name) {
    return new JSpinnerFixture(robot(), findByName(name, JSpinner.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JSplitPaneFixture splitPane() {
    return new JSplitPaneFixture(robot(), findByType(JSplitPane.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JSplitPaneFixture splitPane(@NotNull GenericTypeMatcher<? extends JSplitPane> matcher) {
    return new JSplitPaneFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JSplitPaneFixture splitPane(@Nullable String name) {
    return new JSplitPaneFixture(robot(), findByName(name, JSplitPane.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JTabbedPaneFixture tabbedPane() {
    return new JTabbedPaneFixture(robot(), findByType(JTabbedPane.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JTabbedPaneFixture tabbedPane(@NotNull GenericTypeMatcher<? extends JTabbedPane> matcher) {
    return new JTabbedPaneFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JTabbedPaneFixture tabbedPane(@Nullable String name) {
    return new JTabbedPaneFixture(robot(), findByName(name, JTabbedPane.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JTableFixture table() {
    return new JTableFixture(robot(), findByType(JTable.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JTableFixture table(@NotNull GenericTypeMatcher<? extends JTable> matcher) {
    return new JTableFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JTableFixture table(@Nullable String name) {
    return new JTableFixture(robot(), findByName(name, JTable.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JTextComponentFixture textBox() {
    return new JTextComponentFixture(robot(), findByType(JTextComponent.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JTextComponentFixture textBox(@NotNull GenericTypeMatcher<? extends JTextComponent> matcher) {
    return new JTextComponentFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JTextComponentFixture textBox(@Nullable String name) {
    return new JTextComponentFixture(robot(), findByName(name, JTextComponent.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JToggleButtonFixture toggleButton() {
    return new JToggleButtonFixture(robot(), findByType(JToggleButton.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JToggleButtonFixture toggleButton(@NotNull GenericTypeMatcher<? extends JToggleButton> matcher) {
    return new JToggleButtonFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JToggleButtonFixture toggleButton(@Nullable String name) {
    return new JToggleButtonFixture(robot(), findByName(name, JToggleButton.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JToolBarFixture toolBar() {
    return new JToolBarFixture(robot(), findByType(JToolBar.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JToolBarFixture toolBar(@NotNull GenericTypeMatcher<? extends JToolBar> matcher) {
    return new JToolBarFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JToolBarFixture toolBar(@Nullable String name) {
    return new JToolBarFixture(robot(), findByName(name, JToolBar.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JTreeFixture tree() {
    return new JTreeFixture(robot(), findByType(JTree.class));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JTreeFixture tree(@NotNull GenericTypeMatcher<? extends JTree> matcher) {
    return new JTreeFixture(robot(), find(matcher));
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull JTreeFixture tree(@Nullable String name) {
    return new JTreeFixture(robot(), findByName(name, JTree.class));
  }

  /**
   * Finds a component by type, contained in this fixture's {@code Container}.
   *
   * @param type the type of component to find.
   * @return the found component.
   * @throws ComponentLookupException if a matching component could not be found.
   * @throws ComponentLookupException if more than one matching component is found.
   */
  protected final @NotNull <T extends Component> T findByType(@NotNull Class<T> type) {
    return finder().findByType(target(), type, requireShowing());
  }

  /**
   * Finds a component by name and type, contained in this fixture's {@code Container}.
   *
   * @param name the name of the component to find.
   * @param type the type of component to find.
   * @return the found component.
   * @throws ComponentLookupException if a matching component could not be found.
   * @throws ComponentLookupException if more than one matching component is found.
   */
  protected final @NotNull <T extends Component> T findByName(@Nullable String name, @NotNull Class<T> type) {
    return finder().findByName(target(), name, type, requireShowing());
  }

  /**
   * Finds a {@code Component} using the given {@link GenericTypeMatcher}, contained in this fixture's
   * {@code Container}.
   *
   * @param matcher the matcher to use to find the component.
   * @return the found component.
   * @throws ComponentLookupException if a matching component could not be found.
   * @throws ComponentLookupException if more than one matching component is found.
   */
  protected final @NotNull <T extends Component> T find(@NotNull GenericTypeMatcher<? extends T> matcher) {
    return finder().find(target(), matcher);
  }

  /** {@inheritDoc} */
  @RunsInEDT
  @Override
  public @NotNull <T extends Component, F extends AbstractComponentFixture<?, T, ?>> F with(
      @NotNull ComponentFixtureExtension<T, F> extension) {
    return extension.createFixture(robot(), target());
  }

  /**
   * @return the {@code ComponentFinder} contained in this fixture's {@code Robot}.
   */
  protected final @NotNull ComponentFinder finder() {
    return robot().finder();
  }

  /**
   * @return the timeout to use when looking for a dialog. It's value is 100 ms.
   */
  @Override
  public @NotNull Timeout defaultDialogLookupTimeout() {
    return DEFAULT_DIALOG_LOOKUP_TIMEOUT;
  }
}
