package com.backend.wavelenght.configuration.Intarface;

public interface IConfigStore  {
    IConfigStore read(IConfigItem item);
    IConfigStore write(IConfigItem item);
    IConfigStore delete(IConfigItem item);
    IConfigStore connect();
    IConfigStore disconnect();
    IConfigStore reload();
}
