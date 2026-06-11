// package tests;

// import java.util.UUID;

// import org.testng.annotations.BeforeClass;
// import org.testng.annotations.Test;

// import core.BaseTest;
// import pages.FramesPage;

// public class FramesTest extends BaseTest {
//     private FramesPage framesPage;

//     @BeforeClass
//     public void beforeClass() {
//         framesPage = new FramesPage();

//         logStep("Open frames page");
//         framesPage.openPage("https://demo.automationtesting.in/Frames.html");
//     }

//     @Test(priority = 1)
//     public void singleIframeSuccessfully() {
//         UUID randomUUID = UUID.randomUUID();
//         String randomText = randomUUID.toString();

//         logStep("Switch to single iframe");
//         framesPage.switchToSingleFrame();

//         logStep("Input text");
//         framesPage.inputText(randomText);

//         logStep("Verify input text");
//         verifyEquals(framesPage.getInputText(), randomText, "Verify text in single iframe");

//         logStep("Switch back to default content");
//         framesPage.switchToDefaultContent();
//     }

//     @Test(priority = 2)
//     public void iframeWithinIframeSuccessfully() {
//         UUID randomUUID = UUID.randomUUID();
//         String randomText = randomUUID.toString();

//         logStep("Open iframe within iframe tab");
//         framesPage.openIframeWithinIframeTab();

//         logStep("Switch to parent iframe");
//         framesPage.switchToParentFrame();

//         logStep("Switch to child iframe");
//         framesPage.switchToChildFrame();

//         logStep("Input text");
//         framesPage.inputText(randomText);

//         logStep("Verify input text");
//         verifyEquals(framesPage.getInputText(), randomText, "Verify text in nested iframe");

//         logStep("Switch back to default content");
//         framesPage.switchToDefaultContent();
//     }
// }