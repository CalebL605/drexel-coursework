# Base image with C++ development tools
FROM mcr.microsoft.com/devcontainers/cpp:ubuntu

# Install additional tools
RUN apt-get update && export DEBIAN_FRONTEND=noninteractive \
    && apt-get install -y \
       gdb \
       cmake \
       valgrind \
       git \
       make \
       build-essential \
    && apt-get clean -y && rm -rf /var/lib/apt/lists/*