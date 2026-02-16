#include "utilities.h"
#include <sstream>
#include <iostream>
#include <string>

//Making a function to parse the attributes of a dog object by a certain delimiter given 
std::vector<std::string> tokenize(const std::string& input, char delimiter)
{
    std::vector<std::string> result;
    std::stringstream stream{ input };
    std::string token;
    while (getline(stream, token, delimiter))
    {
        result.push_back(token);
    }
    return result;
}
