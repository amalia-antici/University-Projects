#include <QApplication>
#include "AdminGUI.h"
#include "UserGUI.h"
#include "startWindow.h"
#include "services.h"
#include "repository.h"
#include "repoAdoptCSV.h"
#include "repoAdoptHTML.h"

int main(int argc, char* argv[]) {
    QApplication app(argc, argv);

    //Show the start up dialog window 
    StartupDialog dialog;
    if (dialog.exec() != QDialog::Accepted) {
        return 0;
    }

    //Select file for user mode 
    std::unique_ptr<RepoAdoptNormal> repoAdopt;
    QString fileType = dialog.getFileType();
    if (fileType == "CSV")
        repoAdopt = std::make_unique<RepoAdoptCSV>("adopt.csv");
    else
        repoAdopt = std::make_unique<RepoAdoptHTML>("adopt.html");

    Repository repo("dogs.txt");
    Services services(repo, *repoAdopt);

    //Get mode (user/admin)
    QString mode = dialog.getMode();

    //defining the gui
    QWidget* mainWindow = nullptr;
    if (mode == "Admin") {
        mainWindow = new AdminGUI(services);  
    }
    else if (mode == "User") {
        mainWindow = new UserGUI(services);
    }

    if (mainWindow) {
        mainWindow->show();
    }

    return app.exec(); 
}
//1,Labrador,Max,2,https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSMpa1pWFtXklZuQEzpJpm2itl3Iz_vZhDazQ&s
//2,Beagle,Flori,3,https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSt2Ymmx_d8vzy4BIeG6s53zX2vuSGTIXabRA&s
//3,Poodle,Thor,7,https://www.vidavetcare.com/wp-content/uploads/sites/234/2022/04/standard-poodle-dog-breed-info.jpeg
//4,Pug,Mojo,4,https://image.petmd.com/files/inline-images/pug-4.jpg?VersionId=gXnRJlkE4yObYKQD9B4p8ds7SsMufncV
//5,Beagle,Baby,0,https://www.akc.org/wp-content/uploads/2021/01/Beagle-puppy-standing-in-the-grass-1-500x486.jpeg
//6,Labrador,Mia,1,https://images.wagwalkingweb.com/media/daily_wag/blog_articles/hero/1670938235.1927571/fun-facts-about-labrador-retrievers.jpg
//7,Bichon,Lola,10,https://www.zooplus.ro/ghid/wp-content/uploads/2023/02/Bichon-maltez.webp
//8,Beagle,Little,7,https://cdn.pixabay.com/photo/2020/07/06/03/57/beagle-5375285_1280.jpg
//9,Fox Terrier,Pucky,5,https://www.megapet.ro/continut/upload/articole/fox-terrier-megapet.jpg
//10,Bulldog,Cecilia,13,https://rasedecaini.ro/wp-content/uploads/2019/05/Bulldog-Francez.jpg