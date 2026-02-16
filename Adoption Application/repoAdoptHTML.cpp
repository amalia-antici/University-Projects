#include "repoAdoptHTML.h"
#include "exceptions.h"

void RepoAdoptHTML::addDogAdoption(const Dog& dog)
{
    adoptionList.push_back(dog);
    saveToTextFile();
}

void RepoAdoptHTML::saveToTextFile()
{
    std::ofstream os(this->filepath);
    if (!os.is_open())
        throw FileException("File could not be opened for saving! File: " + this->filepath);

    os << "<!DOCTYPE html>" << '\n';
    os << "<html>" << '\n';
    os << "<head>" << '\n';
    os << "    <title>Adoption List</title>" << '\n';
    os << "</head>" << '\n';
    os << "<body>" << '\n';
    os << "<table border=\"1\">" << '\n';
    os << "    <tr>" << '\n';
    os << "        <td>ID</td>" << '\n';
    os << "        <td>Breed</td>" << '\n';
    os << "        <td>Name</td>" << '\n';
    os << "        <td>Age</td>" << '\n';
    os << "        <td>Photograph</td>" << '\n';
    os << "    </tr>" << '\n';

    for (auto& el : adoptionList)
    {
        os << "    <tr>" << '\n';
        os << "        <td>" << el.getDogID() << "</td>" << '\n';
        os << "        <td>" << el.getBreed() << "</td>" << '\n';
        os << "        <td>" << el.getName() << "</td>" << '\n';
        os << "        <td>" << el.getAge() << "</td>" << '\n';
        os << "        <td><a href=\"" << el.getPhotograph() << "\">Link</a></td>" << '\n';
        os << "    </tr>" << '\n';
    }

    os << "</table>" << '\n';
    os << "</body>" << '\n';
    os << "</html>" << '\n';

    os.close();
}

void RepoAdoptHTML::viewFromWhat()
{
    std::string command = "start " + this->filepath;
    int result = system(command.c_str());
    if (result != 0)
    {
        throw FileException("File could not be opened to view from browser!");
    }
}
