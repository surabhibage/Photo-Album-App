# Photo Album App

A simple Java Swing desktop app for managing a photo album. It demonstrates an MVC-style structure and includes features to add, delete, view, and sort photos. The app is intended as a small educational project showcasing UI with Swing, basic model/view/controller separation, and the Strategy pattern for sorting.

## Features
- Add photos by providing name, file path, and date added
- Delete photos by name
- View thumbnails and a larger center image
- Navigate through photos with Next / Previous
- Sort photos by name, date, or file size (Strategy pattern)

## Stack
- Language(s): Java (SE)
- Framework / runtime: Java SE (Swing)
- Notable patterns: MVC (Model-View-Controller), Strategy pattern for sorting, simple Iterator usage

## Repository layout
```
src/
  PhotoAlbumApp.java        # main(): builds UI and wires MVC components
  PhotoAlbumModel.java      # Model: stores ArrayList<Photo>, add/delete/sort/iterate
  PhotoAlbumView.java       # View: base view + LeftPanel (thumbnails) + CenterPanel (main image)
  PhotoAlbumController.java # Controller: bottom-panel buttons and action listeners
  Photo.java                # Photo POJO (name, filePath, dateAdded, fileSize)
  SortingStrategy.java      # SortingStrategy interface
  SortByName.java           # Strategy: sort by name
  SortByDate.java           # Strategy: sort by date
  SortBySize.java           # Strategy: sort by file size
  AlbumIterator.java        # Iterator helper to navigate photos
  Iterator.java             # Iterator interface/abstraction
  googledoc.txt             # small doc note
  hw3.zip/hw3/              # homework/sample resources
.vscode/
  settings.json             # workspace settings (source path, output path)
bin/                        # compiled class files (generated)
lib/                        # external jars (if any)
README.md                   # this file
```

## How it works (high level)
- PhotoAlbumApp creates a JFrame, then constructs a PhotoAlbumView and PhotoAlbumModel and wires them together.
- The Controller (PhotoAlbumController) creates the bottom-panel buttons and registers action listeners. When users interact, the controller calls methods on the model.
- The Model (PhotoAlbumModel) mutates data (add/delete/sort) and calls view.notifyRepaint() to refresh the UI. It also handles loading images for display.
- The View (PhotoAlbumView) contains LeftPanel (thumbnails) and CenterPanel (main image). LeftPanel renders thumbnails by iterating the model's photo list; CenterPanel displays the currently selected image.

## MVC mapping to code
- Model: src/PhotoAlbumModel.java
  - Holds ArrayList<Photo> photos
  - Methods: addPhoto(), deletePhoto(), nextOrPreviousPhoto(int), sortByNameByDateBySize(SortingStrategy)
  - Notifies the view via view.notifyRepaint()

- View: src/PhotoAlbumView.java
  - Base view class plus inner classes LeftPanel and CenterPanel
  - LeftPanel: showThumbnails() and notifyRepaintForThumbnails()
  - CenterPanel: displayCenterImage(JLabel) to show the main picture
  - notifyRepaint() is the top-level repainting method that iterates all registered views

- Controller: src/PhotoAlbumController.java
  - Creates UI buttons and registers action listeners
  - Calls model.addPhoto(), model.deletePhoto(), model.nextOrPreviousPhoto(index), model.sortByNameByDateBySize(strategy)

- Data object: src/Photo.java — a POJO for photo metadata

## Key classes and responsibilities
- PhotoAlbumApp.java: Application entry point, configures the main JFrame and panels, constructs model/view/controller
- PhotoAlbumModel.java: Data and business logic; shows dialogs for add/delete; sorts and instructs view to repaint
- PhotoAlbumView.java: UI components, painting logic, thumbnail & center-image rendering
- PhotoAlbumController.java: User input handlers (button action listeners)

## Build & run
Requirements:
- Java 8 or newer

Basic compile & run from repo root:

Unix/macOS:
```bash
# compile all .java files and place classes in bin/
javac -d bin -sourcepath src $(find src -name "*.java")

# run
java -cp bin PhotoAlbumApp
```

Windows (PowerShell):
```powershell
javac -d bin -sourcepath src (Get-ChildItem -Recurse -Filter *.java -Name | ForEach-Object { "src\$_" })
java -cp bin PhotoAlbumApp
```

If you have jars in lib/, include them on the classpath:
```bash
javac -d bin -cp "lib/*" src/*.java
java -cp "bin:lib/*" PhotoAlbumApp   # On Windows replace : with ;
```

## Usage notes
- Add Photo: enter Name, FilePath (absolute or relative) and Date in M/d/yyyy format (e.g., 7/28/2026).
- Delete Photo: enter the exact Name to remove all photos with that name.
- Navigation: use Next and Previous to move through the photo list. The controller maintains a simple index for this.
- Sorting: click a sort button to reorder photos and refresh the view.

## Design notes and suggestions
- Current coupling: Model holds a direct reference to View and calls view.notifyRepaint(); likewise the View accesses the Model. This is simple but tightly coupled. Consider using listener interfaces or Observer pattern to decouple model→view updates.
- notifyRepaint() calls model.nextOrPreviousPhoto(0) which produces a control flow where the view calls back into the model; consider separating concerns so view repainting is purely view-side logic and the model exposes a "current photo" accessor instead.
- Input validation: add robust validation for date parsing and file existence; consider displaying error dialogs rather than plain JLabels appended to forms.
- Persistence: currently photos only exist in memory. Add serialization (JSON, XML) or a small local DB to persist between runs.

## Tests
No automated tests are included. For maintainability, consider adding JUnit tests for sorting logic and for manipulating the Photo model.

## Contributing
Contributions are welcome. Typical workflow:
1. Fork the repo
2. Create a feature branch
3. Add tests where appropriate
4. Open a pull request with a clear description of changes

## License
No license specified. If you plan to make this public for reuse, add a LICENSE file (for example, MIT or Apache-2.0).

---

If you want, I can commit this README to the repository for you. I can also:
- add a CONTRIBUTING.md with guidance for contributors,
- add a simple persistence layer to save the photo list between runs,
- or refactor notifyRepaint() and the model/view interaction to reduce coupling and improve testability.
