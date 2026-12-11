# Base image with C++ development tools
FROM mcr.microsoft.com/devcontainers/cpp:ubuntu

# Install additional tools
RUN apt-get update && export DEBIAN_FRONTEND=noninteractive \
    && apt-get -y upgrade \
    && apt-get install -y \
       gdb \
       cmake \
       valgrind \
       git \
       make \
       build-essential \
       texlive \
       texlive-latex-extra \
       texlive-fonts-recommended \
       texlive-science \
       latexmk \
    && apt-get clean -y && rm -rf /var/lib/apt/lists/*

# Set python3 as default "python"
RUN update-alternatives --install /usr/bin/python python /usr/bin/python3 1
