#include "repoAdoptCSV.h"
#include "exceptions.h"

void RepoAdoptCSV::viewFromWhat()
{
	std::string command = "start excel " + this->filepath;
	int result = system(command.c_str());
	if (result != 0)
	{
		throw FileException("File could not be open for viewing in Excel!");
	}
}
