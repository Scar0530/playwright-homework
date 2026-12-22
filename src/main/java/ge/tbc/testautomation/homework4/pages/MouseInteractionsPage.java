package ge.tbc.testautomation.homework4.pages;

import com.microsoft.playwright.Page;

public class MouseInteractionsPage {

    public final Page page;

    public MouseInteractionsPage(Page page) {
        this.page = page;
    }

    // Buttons page
    public final String doubleClickButton = "#doubleClickBtn";
    public final String rightClickButton = "#rightClickBtn";

    public final String doubleClickMessage = "#doubleClickMessage";
    public final String rightClickMessage = "#rightClickMessage";

    // Droppable page
    public final String simpleTab = "#droppableExample-tab-simple";
    public final String simpleSection = "#droppableExample-tabpane-simple";

    public final String dragElement = "#draggable";
    public final String dropTarget = "#droppable";
}
